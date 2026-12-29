val reviews = sc.parallelize(List("great book", "great price great service"))

val counts = reviews
  .flatMap(_.split(" "))
  .map(word => (word, 1))
  .reduceByKey(_ + _)

println(counts.collect().sortBy { case (word, n) => (-n, word) }.mkString(", "))
