order_lines = (web_orders
    .select("order_id", F.to_date("order_date").alias("order_date"), "customer",
            F.explode("items").alias("item"))
    .select("order_id", "order_date",
            F.col("customer.id").alias("customer_id"),
            F.col("customer.city").alias("city"),
            "item.*")
    .withColumn("line_total", F.col("qty") * F.col("price")))

order_lines.orderBy("order_id", "title").show()
