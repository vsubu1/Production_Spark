orders.write.mode("overwrite").option("header", "true").csv("/tmp/bookstore/interview/orders_csv")

spark.read.option("header", "true").option("inferSchema", "true")
  .csv("/tmp/bookstore/interview/orders_csv").printSchema()
