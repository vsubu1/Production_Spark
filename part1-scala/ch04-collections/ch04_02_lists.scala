val orderAmounts = List(45.0, 120.0)

val addedAtEnd = orderAmounts :+ 60.0
val addedAtStart = 10.0 +: orderAmounts

println(addedAtEnd)
println(addedAtStart)
println(orderAmounts)
