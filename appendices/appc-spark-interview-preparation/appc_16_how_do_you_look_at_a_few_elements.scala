val orderIds = sc.parallelize(1001 to 1100)
println(orderIds.take(3).mkString(", "))
println(orderIds.first())
