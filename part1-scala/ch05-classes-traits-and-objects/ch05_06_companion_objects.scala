class Order private (val orderId: Int, val customer: String, val amount: Double) {
  override def toString: String = s"Order($orderId, $customer, $amount)"
}

object Order {
  private var nextId = 1001

  def apply(customer: String, amount: Double): Order = {
    val order = new Order(nextId, customer, amount)
    nextId += 1
    order
  }
}

val order1 = Order("Priya", 45.0)
val order2 = Order("Arjun", 120.0)

println(order1)
println(order2)
