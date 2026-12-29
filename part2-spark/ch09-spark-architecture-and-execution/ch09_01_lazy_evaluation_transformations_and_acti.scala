val numbers = sc.parallelize(1 to 10)

val doubled = numbers.map { n =>
  println(s"Doubling $n")
  n * 2
}

println("No work has been done yet")
