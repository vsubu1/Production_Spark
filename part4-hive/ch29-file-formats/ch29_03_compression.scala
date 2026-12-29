salesDF.write.mode("overwrite").option("compression", "zstd")
  .parquet("/tmp/bookstore/formats/sales_zstd")

val files = new java.io.File("/tmp/bookstore/formats/sales_zstd").list()
println(files.exists(_.endsWith(".zstd.parquet")))
