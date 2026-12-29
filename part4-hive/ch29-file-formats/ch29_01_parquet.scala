val salesDF = Seq(
  (1, "CA", "Jan", 100), (2, "CA", "Feb", 150),
  (3, "US", "Jan", 90),  (4, "US", "Feb", 120)
).toDF("id", "country", "month", "amount")

salesDF.write.partitionBy("country").mode("overwrite").parquet("/tmp/bookstore/formats/sales_parquet")

val readBack = spark.read.parquet("/tmp/bookstore/formats/sales_parquet")
readBack.printSchema()

readBack.where($"country" === "CA").orderBy("id").show()
