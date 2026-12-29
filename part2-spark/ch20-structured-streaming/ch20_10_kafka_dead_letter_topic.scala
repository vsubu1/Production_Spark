import org.apache.spark.sql.DataFrame

// A broken message: amount is text and the JSON is not closed
Seq(("Toronto", """{"order_id":1008,"city":"Toronto","amount":"sixty""""))
  .toDF("key", "value")
  .write.format("kafka")
  .option("kafka.bootstrap.servers", bootstrap)
  .option("topic", "orders").save()

val checked = rawOrders.select(
  $"key", $"value",
  from_json($"value".cast("string"), orderSchema).as("order")
)

def routeBatch(batch: DataFrame, batchId: Long): Unit = {
  batch.persist()
  // Good records go on; a record that did not parse has a null order_id
  batch.filter($"order.order_id".isNotNull).select("order.*")
    .write.mode("append").parquet("/tmp/bookstore/stream/good_orders")
  // Bad records go to the dead-letter topic, untouched, for someone to inspect
  batch.filter($"order.order_id".isNull).select("key", "value")
    .write.format("kafka")
    .option("kafka.bootstrap.servers", bootstrap)
    .option("topic", "orders_dead_letter").save()
  batch.unpersist()
}

checked.writeStream
  .foreachBatch(routeBatch _)
  .option("checkpointLocation", "/tmp/bookstore/stream/checkpoints/route_orders")
  .trigger(Trigger.AvailableNow())
  .start()
  .awaitTermination()

println(s"Good orders: ${spark.read.parquet("/tmp/bookstore/stream/good_orders").count()}")

spark.read.format("kafka")
  .option("kafka.bootstrap.servers", bootstrap)
  .option("subscribe", "orders_dead_letter")
  .load()
  .select($"value".cast("string").as("dead_letter"))
  .show(false)
