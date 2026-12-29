customers = spark.read.format(FORMAT).load(f"{bronze}/customers").drop("_source_file", "_batch_id")
books = spark.read.format(FORMAT).load(f"{bronze}/books").drop("_source_file", "_batch_id")

silver_orders = (deduped_orders
    .join(customers, "customer_id", "left")
    .join(books, "book_id", "left")
    .withColumn("line_total", F.col("quantity") * F.col("unit_price"))
    .withColumn("order_date", F.to_date("order_ts"))
    .select("order_id", "order_ts", "order_date", "customer_id", "name", "city", "tier",
            "book_id", "title", "genre", "quantity", "unit_price", "line_total"))

silver_orders.write.mode("overwrite").partitionBy("order_date").format(FORMAT).save(f"{silver}/orders")

(silver_orders.orderBy("order_id")
    .select("order_id", "order_date", "name", "city", "title", "line_total").show())
