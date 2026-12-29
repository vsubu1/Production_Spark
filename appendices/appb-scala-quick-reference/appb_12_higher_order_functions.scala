def applyToAll(prices: List[Double], rule: Double => Double): List[Double] = prices.map(rule)

val halfPrice = (p: Double) => p / 2
println(applyToAll(List(40.0, 60.0), halfPrice))
