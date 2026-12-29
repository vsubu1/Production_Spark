val orders = Seq(
  (1001, "C1", "Calgary",   "Spark Guide",   1, 50.0,  "2026-09-01"),
  (1002, "C2", "Toronto",   "Scala Basics",  2, 70.0,  "2026-09-01"),
  (1003, "C3", "Vancouver", "Spark Guide",   1, 50.0,  "2026-09-02"),
  (1004, "C1", "Calgary",   "Hive Handbook", 1, 40.0,  "2026-09-03"),
  (1005, "C4", "Toronto",   "Spark Guide",   3, 150.0, "2026-09-03"),
  (1006, "C3", "Vancouver", "Scala Basics",  1, 35.0,  "2026-09-04")
).toDF("order_id", "customer_id", "city", "book", "quantity", "amount", "order_date")

orders.createOrReplaceTempView("orders")

spark.sql("""
  SELECT city, COUNT(*) AS orders, SUM(amount) AS total_sales
  FROM orders
  GROUP BY city
  ORDER BY total_sales DESC
""").show()
