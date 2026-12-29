orders.printSchema()

orders.select("customer", "city", "amount").show(3)

orders.filter($"amount" > 60).show()
