val cachedOrders = sc.parallelize(Seq(50.0, 70.0, 150.0), 1).map { amount =>
  println(s"Processing $amount")
  amount * 1.05
}.cache()

println(s"Count: ${cachedOrders.count()}")
println(s"Total: ${cachedOrders.sum()}")
