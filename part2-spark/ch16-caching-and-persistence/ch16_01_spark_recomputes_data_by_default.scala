val orders = sc.parallelize(Seq(50.0, 70.0, 150.0), 1).map { amount =>
  println(s"Processing $amount")
  amount * 1.05
}

println(s"Count: ${orders.count()}")
println(s"Total: ${orders.sum()}")
