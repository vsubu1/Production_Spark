orders.write.format("delta").mode("overwrite").saveAsTable("orders_delta")

spark.sql("SELECT city, SUM(amount) AS total FROM orders_delta GROUP BY city ORDER BY city").show()
