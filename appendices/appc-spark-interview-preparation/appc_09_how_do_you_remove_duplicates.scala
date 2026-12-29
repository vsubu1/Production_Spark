val cities = sc.parallelize(List("Calgary", "Toronto", "Calgary", "Calgary"))
println(cities.distinct().collect().sorted.mkString(", "))
