// The producer retried, so order 1002 is in the topic twice
Seq(("Toronto", """{"order_id":1002,"city":"Toronto","amount":70.0,"order_time":"2026-09-26T10:02:00"}"""))
  .toDF("key", "value")
  .write.format("kafka")
  .option("kafka.bootstrap.servers", bootstrap)
  .option("topic", "orders").save()

val uniqueOrders = rawOrders
  .select(from_json($"value".cast("string"), orderSchema).as("order"))
  .select("order.*")
  .filter($"order_id".isNotNull)
  .withWatermark("order_time", "10 minutes")
  .dropDuplicatesWithinWatermark("order_id")

uniqueOrders.writeStream
  .format("delta")
  .outputMode("append")
  .option("checkpointLocation", "/tmp/bookstore/stream/checkpoints/orders_delta")
  .trigger(Trigger.AvailableNow())
  .start("/tmp/bookstore/delta/stream_orders")
  .awaitTermination()

spark.read.format("delta").load("/tmp/bookstore/delta/stream_orders")
  .groupBy("city").agg(count("*").as("orders"), sum("amount").as("sales"))
  .orderBy("city").show()
