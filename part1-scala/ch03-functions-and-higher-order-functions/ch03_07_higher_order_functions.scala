def discountOf(percent: Double): Double => Double = {
  amount => amount * (1 - percent / 100)
}

val blackFridayDiscount = discountOf(25)

println(blackFridayDiscount(200.0))
