def shippingCost(ratePerKg: Double)(weightKg: Double): Double = ratePerKg * weightKg

val standard = shippingCost(4.0) _
println(standard(2.5))
