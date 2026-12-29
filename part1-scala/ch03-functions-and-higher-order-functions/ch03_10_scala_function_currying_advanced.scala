def addTax(rate: Double)(amount: Double): Double = amount + amount * rate

println(addTax(0.05)(100.0))
