val reviews = sc.parallelize(Seq(
  "great book great price",
  "fast delivery",
  "great delivery"
))

val wordCounts = reviews
  .flatMap(line => line.split(" "))
  .map(word => (word, 1))
  .reduceByKey(_ + _)

wordCounts.collect().sorted.foreach(println)
