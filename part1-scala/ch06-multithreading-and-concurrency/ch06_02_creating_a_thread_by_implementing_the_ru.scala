class OrderTask(orderId: Int) extends Runnable {
  override def run(): Unit = {
    println(s"Processing order $orderId on ${Thread.currentThread().getName}")
  }
}

for (orderId <- 1001 to 1003) {
  val thread = new Thread(new OrderTask(orderId), s"worker-$orderId")
  thread.start()
}
