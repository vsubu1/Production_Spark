val jsonDF = spark.read.json("/tmp/bookstore/orders_json")

jsonDF.printSchema()
