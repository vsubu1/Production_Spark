case class Order(orderId: Int, customer: String, amount: Double)

val order1 = Order(1001, "Priya", 200.0)
val order2 = Order(1001, "Priya", 200.0)
val corrected = order1.copy(amount = 250.0)

println(order1)
println(order1 == order2)
println(corrected)
