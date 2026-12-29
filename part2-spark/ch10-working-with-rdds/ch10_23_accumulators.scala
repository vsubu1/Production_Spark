val invalidCount = sc.longAccumulator("Invalid orders")

val rawLines = sc.parallelize(Seq(
  "1001,Priya,Calgary,Spark Guide,1,50.0",
  "1002,Arjun,Toronto,Scala Basics,2,N/A",
  "1003,Maria,Vancouver,Spark Guide,1,50.0",
  "1004,Chen,Toronto,Hive Handbook,1,"
))

val validAmounts = rawLines.flatMap { line =>
  val fields = line.split(",", -1)
  fields(5).toDoubleOption match {
    case Some(amount) => Some(amount)
    case None =>
      invalidCount.add(1)
      None
  }
}

println(s"Total of valid orders: ${validAmounts.sum()}")
println(s"Invalid orders: ${invalidCount.value}")
