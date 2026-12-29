class Order(val orderId: Int, val customer: String, val amount: Double) {

  def tax: Double = amount * 0.05

  def total: Double = amount + tax

  override def toString: String = s"Order($orderId, $customer, $amount)"
}

val order = new Order(1001, "Priya", 200.0)

println(order.customer)
println(order.total)
println(order)
