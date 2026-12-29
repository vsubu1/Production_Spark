val september = sc.parallelize(List("C1", "C2"))
val october = sc.parallelize(List("C2", "C3"))
println(september.union(october).collect().mkString(", "))
