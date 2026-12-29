val orderDS = Seq(
  Order(1001, "Priya", "Calgary", 50.0),
  Order(1002, "Arjun", "Toronto", 70.0),
  Order(1005, "Chen", "Toronto", 150.0)
).toDS()

orderDS.show()
