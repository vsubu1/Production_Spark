val provinces = sc.parallelize(Seq(
  ("Calgary", "AB"), ("Toronto", "ON"), ("Montreal", "QC")
))

println(salesByCity.join(provinces).collect().sorted.mkString("\n"))
println()
println(salesByCity.leftOuterJoin(provinces).collect().sorted.mkString("\n"))
