val calgaryOnly = spark.read.parquet("/tmp/bookstore/orders_by_city").where($"city" === "Calgary")

calgaryOnly.orderBy("order_id").show()
