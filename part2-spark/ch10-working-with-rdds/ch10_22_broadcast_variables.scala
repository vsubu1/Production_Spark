val discountRates = Map("Calgary" -> 0.10, "Toronto" -> 0.05)
val discountsBC = sc.broadcast(discountRates)

val discounted = cityAmounts.map { case (city, amount) =>
  val rate = discountsBC.value.getOrElse(city, 0.0)
  (city, amount * (1 - rate))
}

discounted.collect().foreach(println)
