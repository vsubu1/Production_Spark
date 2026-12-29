val amounts = sc.parallelize(Seq(50.0, 70.0, 50.0, 40.0, 150.0, 35.0), 3)

println(amounts.count())
println(amounts.collect().mkString(", "))
println(amounts.take(2).mkString(", "))
println(amounts.first())
