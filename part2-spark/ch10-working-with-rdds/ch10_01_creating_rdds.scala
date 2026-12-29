val amounts = sc.parallelize(Seq(45.0, 120.0, 30.0, 80.0), 2)

println(amounts.getNumPartitions)
println(amounts.sum())
