orders.write.mode("overwrite").parquet("/tmp/bookstore/orders_tuning")

spark.read.parquet("/tmp/bookstore/orders_tuning")
  .where($"amount" > 55)
  .select("order_id", "amount")
  .explain()
