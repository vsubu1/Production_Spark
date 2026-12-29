salesDF.write.mode("overwrite").orc("/tmp/bookstore/formats/sales_orc")

println(spark.read.orc("/tmp/bookstore/formats/sales_orc").where($"amount" > 100).count())
