object OrderStatus extends Enumeration {
  type OrderStatus = Value
  val Placed, Shipped, Delivered, Cancelled = Value
}

import OrderStatus._

val currentStatus = Shipped

if (currentStatus == Shipped) println("The order is on its way")

OrderStatus.values.foreach(println)
