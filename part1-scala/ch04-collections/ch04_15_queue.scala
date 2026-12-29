import scala.collection.mutable

val pendingOrders = mutable.Queue[Int]()

pendingOrders.enqueue(1001)
pendingOrders.enqueue(1002)
pendingOrders ++= List(1003, 1004)

println(s"Pending orders: $pendingOrders")

val nextOrder = pendingOrders.dequeue()
println(s"Processing order $nextOrder")
println(s"Pending orders: $pendingOrders")
