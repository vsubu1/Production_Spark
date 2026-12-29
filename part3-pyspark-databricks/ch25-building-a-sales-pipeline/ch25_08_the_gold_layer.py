orders = spark.read.format(FORMAT).load(f"{silver}/orders")

daily_city_sales = (orders
    .groupBy("order_date", "city")
    .agg(F.count("order_id").alias("orders"),
         F.sum("quantity").alias("books_sold"),
         F.sum("line_total").alias("revenue"))
    .orderBy("order_date", "city"))

daily_city_sales.write.mode("overwrite").format(FORMAT).save(f"{gold}/daily_city_sales")
daily_city_sales.show()
