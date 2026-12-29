val orders = Seq(
  ("Priya", "Calgary", 45.0),
  ("Arjun", "Toronto", 120.0),
  ("Maria", "Calgary", 80.0)
).toDF("customer", "city", "amount")

orders.groupBy("city").avg("amount").orderBy("city").show()
