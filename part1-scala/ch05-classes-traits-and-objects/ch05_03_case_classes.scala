case class Order(orderId: Int, customer: String, amount: Double)

def shippingMethod(order: Order): String = order match {
  case Order(_, _, amount) if amount >= 200 => "Express (free)"
  case Order(_, "Priya", _)                 => "Standard (loyal customer discount)"
  case _                                    => "Standard"
}

println(shippingMethod(Order(1001, "Priya", 250.0)))
println(shippingMethod(Order(1002, "Priya", 40.0)))
println(shippingMethod(Order(1003, "Arjun", 40.0)))
