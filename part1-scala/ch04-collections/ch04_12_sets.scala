val orderCities = List("Calgary", "Toronto", "Calgary", "Vancouver", "Toronto")

val uniqueCities = orderCities.toSet

println(uniqueCities.size)
println(uniqueCities.contains("Calgary"))
