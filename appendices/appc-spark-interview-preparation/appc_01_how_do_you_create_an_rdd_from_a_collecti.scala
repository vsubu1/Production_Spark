val prices = sc.parallelize(List(50.0, 35.0, 15.0, 22.0), 2)
println(prices.collect().mkString(", "))
println(prices.getNumPartitions)
