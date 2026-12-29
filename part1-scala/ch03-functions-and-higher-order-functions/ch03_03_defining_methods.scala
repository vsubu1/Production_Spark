def calculateTax(amount: Double, rate: Double = 0.05): Double = amount * rate

println(calculateTax(100.0))
println(calculateTax(100.0, 0.13))
