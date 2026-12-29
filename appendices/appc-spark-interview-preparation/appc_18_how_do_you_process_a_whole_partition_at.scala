val quantities = sc.parallelize(1 to 6, 3)
println(quantities.mapPartitions(it => Iterator(it.sum)).collect().mkString(", "))
