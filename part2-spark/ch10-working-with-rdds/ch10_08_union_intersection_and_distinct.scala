val september = sc.parallelize(Seq("Priya", "Arjun", "Maria", "Priya"))
val october = sc.parallelize(Seq("Maria", "Chen", "Priya"))

println(september.union(october).collect().sorted.mkString(", "))
println(september.intersection(october).collect().sorted.mkString(", "))
println(september.distinct().collect().sorted.mkString(", "))
