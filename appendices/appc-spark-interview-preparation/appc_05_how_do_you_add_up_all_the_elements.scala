val amounts = sc.parallelize(List(50, 70, 40, 150))
println(amounts.reduce(_ + _))
println(amounts.sum())
