val nums = sc.parallelize(List(1, 2, 3))

println(nums.map(x => List(x, x * 10)).collect().mkString(", "))
println(nums.flatMap(x => List(x, x * 10)).collect().mkString(", "))
