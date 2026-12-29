val orders = Seq(
  (1001, "Priya", "Calgary", "Spark Guide", 1, 50.0),
  (1002, "Arjun", "Toronto", "Scala Basics", 2, 70.0),
  (1003, "Maria", "Vancouver", "Spark Guide", 1, 50.0),
  (1004, "Priya", "Calgary", "Hive Handbook", 1, 40.0),
  (1005, "Chen", "Toronto", "Spark Guide", 3, 150.0),
  (1006, "Maria", "Vancouver", "Scala Basics", 1, 35.0)
).toDF("order_id", "customer", "city", "book", "quantity", "amount")

orders.show()
