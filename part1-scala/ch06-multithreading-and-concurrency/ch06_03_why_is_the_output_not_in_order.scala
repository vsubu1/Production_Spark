val threads = (1001 to 1003).map { orderId =>
  new Thread(() => println(s"Order $orderId processed"))
}

threads.foreach(_.start())
threads.foreach(_.join())

println("All orders processed")
