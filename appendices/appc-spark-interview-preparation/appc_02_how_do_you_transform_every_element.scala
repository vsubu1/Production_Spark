val withTax = sc.parallelize(List(40.0, 60.0)).map(p => p * 1.05)
println(withTax.collect().mkString(", "))
