def calculateTax(amount: Double, rate: Double): Double = {
  amount * rate
}

println(calculateTax(200.0, 0.05))
