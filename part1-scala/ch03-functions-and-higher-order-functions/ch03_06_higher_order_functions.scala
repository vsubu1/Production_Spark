def applyPromotion(amount: Double, promotion: Double => Double): Double = {
  promotion(amount)
}

val tenPercentOff = (amount: Double) => amount * 0.9
val tenDollarsOff = (amount: Double) => amount - 10

println(applyPromotion(100.0, tenPercentOff))
println(applyPromotion(100.0, tenDollarsOff))
