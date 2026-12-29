val stock = sc.parallelize(List(("Spark Guide", 12), ("Maple Tales", 5), ("Scala Basics", 8)))

println(stock.sortByKey().collect().mkString(", "))
println(stock.sortBy(_._2, ascending = false).collect().mkString(", "))
