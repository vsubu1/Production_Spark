val orderAmounts = List(40.0, 120.0, 60.0)

val discounted = for (amount <- orderAmounts if amount > 50) yield amount * 0.9

println(discounted)
