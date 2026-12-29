val citySales = sc.parallelize(List(("Calgary", 50), ("Toronto", 70), ("Calgary", 40)))

println(citySales.groupByKey().mapValues(_.sum).collect().sorted.mkString(", "))
println(citySales.reduceByKey(_ + _).collect().sorted.mkString(", "))
