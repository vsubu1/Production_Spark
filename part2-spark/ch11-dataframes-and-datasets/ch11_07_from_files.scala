val parquetDF = spark.read.parquet("/tmp/bookstore/orders_parquet")

println(parquetDF.count())
