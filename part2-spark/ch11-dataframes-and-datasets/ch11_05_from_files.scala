val csvDF = spark.read
  .option("header", "true")
  .option("inferSchema", "true")
  .csv("/tmp/bookstore/orders_csv")

csvDF.printSchema()
