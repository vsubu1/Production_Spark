val cityAmounts = orderLines.map { line =>
  val f = line.split(",")
  (f(2), f(5).toDouble)
}
