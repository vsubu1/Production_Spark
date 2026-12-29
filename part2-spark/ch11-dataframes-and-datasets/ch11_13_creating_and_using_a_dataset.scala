orderDS.collect().foreach {
  case Order(id, customer, _, amount) if amount >= 100 =>
    println(s"Order $id by $customer qualifies for free shipping")
  case Order(id, _, _, _) =>
    println(s"Order $id pays the standard shipping charge")
}
