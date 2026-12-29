val largeOrders = spark.readStream.schema(orderSchema).json(inputDir + "/*")
  .where($"amount" >= 50)
  .select("order_id", "city", "amount")

largeOrders.writeStream
  .format("memory")
  .queryName("large_orders")
  .outputMode("append")
  .option("checkpointLocation", "/tmp/bookstore/stream/checkpoints/large_orders")
  .trigger(Trigger.AvailableNow())
  .start()
  .awaitTermination()

spark.sql("SELECT * FROM large_orders ORDER BY order_id").show()
