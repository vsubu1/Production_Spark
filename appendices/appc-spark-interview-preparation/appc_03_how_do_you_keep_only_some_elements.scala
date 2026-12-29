val quantities = sc.parallelize(1 to 10)
println(quantities.filter(_ >= 7).collect().mkString(", "))
