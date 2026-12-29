val orderAmounts = List(45.0, 120.0, 30.0, 80.0)

val withTax = orderAmounts.map(amount => amount * 1.05)
val largeOrders = withTax.filter(amount => amount > 50)

println(withTax)
println(largeOrders)
