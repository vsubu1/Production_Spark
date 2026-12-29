import spark.implicits._

val orders = Seq(
  (1001, "Priya", "Calgary", 45.0),
  (1002, "Arjun", "Toronto", 120.0),
  (1003, "Maria", "Vancouver", 80.0)
)

val ordersDF = orders.toDF("order_id", "customer", "city", "amount")

ordersDF.filter($"amount" > 50).show()
