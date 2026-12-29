Seq((1001, 50.0)).toDF("order_id", "amount")
  .write.mode("overwrite").parquet("/tmp/bookstore/formats/orders_evolving/month=2026-09")

Seq((1101, 70.0, "web")).toDF("order_id", "amount", "channel")
  .write.mode("overwrite").parquet("/tmp/bookstore/formats/orders_evolving/month=2026-10")

val merged = spark.read.option("mergeSchema", "true").parquet("/tmp/bookstore/formats/orders_evolving")

merged.printSchema()
merged.orderBy("order_id").show()
