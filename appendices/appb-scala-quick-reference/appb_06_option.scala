val discounts = Map("Gold" -> 0.10, "Silver" -> 0.05)

println(discounts.get("Gold"))
println(discounts.get("Bronze"))
println(discounts.get("Bronze").getOrElse(0.0))
