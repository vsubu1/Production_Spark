case class Order(id: Int, city: String, status: String = "Placed")

val placed = Order(1001, "Calgary")
val shipped = placed.copy(status = "Shipped")
println(placed)
println(shipped)
