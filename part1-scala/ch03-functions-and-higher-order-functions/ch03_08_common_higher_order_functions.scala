val orderAmounts = List(45.0, 120.0, 30.0, 80.0)

val withTax = orderAmounts.map(amount => amount * 1.05)
val largeOrders = orderAmounts.filter(amount => amount > 50)
val totalSales = orderAmounts.reduce((a, b) => a + b)

println(s"With tax: $withTax")
println(s"Large orders: $largeOrders")
println(s"Total sales: $totalSales")
