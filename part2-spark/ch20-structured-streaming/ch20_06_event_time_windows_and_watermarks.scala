val windowedSales = spark.readStream.schema(orderSchema).json(inputDir + "/*")
  .withWatermark("order_time", "10 minutes")
  .groupBy(window($"order_time", "5 minutes"), $"city")
  .agg(sum("amount").as("sales"))
  .select($"window.start".as("window_start"), $"window.end".as("window_end"), $"city", $"sales")

windowedSales.writeStream
  .format("memory")
  .queryName("windowed_sales")
  .outputMode("complete")
  .option("checkpointLocation", "/tmp/bookstore/stream/checkpoints/windowed_sales")
  .trigger(Trigger.AvailableNow())
  .start()
  .awaitTermination()

spark.sql("SELECT * FROM windowed_sales ORDER BY window_start, city").show()
