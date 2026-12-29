val typed = orders.withColumn("order_date", $"order_date".cast("date"))

typed.select("order_id", "order_date").printSchema()
