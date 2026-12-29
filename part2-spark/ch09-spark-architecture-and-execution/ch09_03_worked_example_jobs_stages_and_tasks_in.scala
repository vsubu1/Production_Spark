val rdd = sc.parallelize(1 to 1000, 4)   // 4 partitions

// Job 1: narrow transformations only, so one stage with 4 tasks
val total = rdd.map(_ * 2).filter(_ > 100).count()
println(s"Job 1 result: $total")

// Job 2: reduceByKey needs a shuffle, so two stages
val sumsByLastDigit = rdd.map(x => (x % 10, x)).reduceByKey(_ + _)
println(s"Job 2 result: ${sumsByLastDigit.collect().sorted.take(3).mkString(", ")}")
