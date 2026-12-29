val numbers = sc.parallelize(1 to 100)

println(numbers.sample(withReplacement = false, fraction = 0.1, seed = 42).collect().mkString(", "))
