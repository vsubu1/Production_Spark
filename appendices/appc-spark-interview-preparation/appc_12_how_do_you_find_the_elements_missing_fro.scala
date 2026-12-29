val september = sc.parallelize(List("C1", "C2", "C4"))
val october = sc.parallelize(List("C2", "C3", "C4"))
println(september.subtract(october).collect().mkString(", "))
