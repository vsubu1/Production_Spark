def calculateTax(amount: Double, rate: Double = 0.05): Double = amount * rate

println(calculateTax(rate = 0.15, amount = 100.0))
