val withGroup = cityAmounts.groupByKey().mapValues(_.sum)
val withReduce = cityAmounts.reduceByKey(_ + _)

println(withGroup.collect().sorted.mkString(", "))
println(withReduce.collect().sorted.mkString(", "))
