// The job stops. Meanwhile, two more orders arrive in the topic.
Seq(
  ("Calgary", """{"order_id":1006,"city":"Calgary","amount":25.0,"order_time":"2026-09-26T10:07:00"}"""),
  ("Toronto", """{"order_id":1007,"city":"Toronto","amount":60.0,"order_time":"2026-09-26T10:08:00"}""")
).toDF("key", "value")
  .write.format("kafka")
  .option("kafka.bootstrap.servers", bootstrap)
  .option("topic", "orders").save()

// We start the same query again, with the same checkpoint
val secondRun = runOrders()
secondRun.awaitTermination()

// The second run read only the two new orders: nothing lost, nothing repeated
spark.read.parquet("/tmp/bookstore/stream/kafka_orders")
  .select("order_id", "city", "amount").orderBy("order_id").show()

// The checkpoint keeps the next offset to read for each partition
val progress = secondRun.lastProgress
println(s"Rows read in this run: ${progress.numInputRows}")
println(s"Offsets after this run: ${progress.sources(0).endOffset}")
