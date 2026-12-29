val customerAmounts = orderLines.map { line =>
  val fields = line.split(",")
  (fields(1), fields(5).toDouble)
}

customerAmounts.take(3).foreach(println)
