class OrderProcessor(orderId: Int) extends Thread {
  override def run(): Unit = {
    println(s"Processing order $orderId on ${Thread.currentThread().getName}")
  }
}

for (orderId <- 1001 to 1003) {
  val thread = new OrderProcessor(orderId)
  thread.setName(s"worker-$orderId")
  thread.start()
}
