orders.createOrReplaceTempView("orders")
spark.sql("SELECT city, SUM(qty) AS books FROM orders GROUP BY city ORDER BY books DESC, city").show()
