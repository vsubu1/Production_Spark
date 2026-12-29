val orders = Seq(
  (1001, "C1", "Calgary",   "Spark Guide",   1, Some(50.0),  "2026-09-01"),
  (1002, "C2", "Toronto",   "Scala Basics",  2, Some(70.0),  "2026-09-01"),
  (1003, "C3", "Vancouver", "Spark Guide",   1, Some(50.0),  "2026-09-02"),
  (1004, "C1", "Calgary",   "Hive Handbook", 1, Some(40.0),  "2026-09-03"),
  (1005, "C4", "Toronto",   "Spark Guide",   3, Some(150.0), "2026-09-03"),
  (1006, "C3", null,        "Scala Basics",  1, Some(35.0),  "2026-09-04"),
  (1007, "C5", "Calgary",   "Spark Guide",   2, None,        "2026-09-05"),
  (1005, "C4", "Toronto",   "Spark Guide",   3, Some(150.0), "2026-09-03")
).toDF("order_id", "customer_id", "city", "book", "quantity", "amount", "order_date")

val customers = Seq(
  ("C1", "Priya", "Gold"),
  ("C2", "Arjun", "Silver"),
  ("C3", "Maria", "Gold"),
  ("C4", "Chen",  "Bronze"),
  ("C6", "Omar",  "Silver")
).toDF("customer_id", "name", "tier")

orders.show()
