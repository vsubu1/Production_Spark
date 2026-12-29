import org.apache.spark.sql.streaming.Trigger

val query = salesByCity.writeStream
  .format("memory")
  .queryName("sales_by_city")
  .outputMode("complete")
  .option("checkpointLocation", "/tmp/bookstore/stream/checkpoints/sales_by_city")
  .trigger(Trigger.AvailableNow())
  .start()

query.awaitTermination()

spark.sql("SELECT * FROM sales_by_city ORDER BY city").show()
