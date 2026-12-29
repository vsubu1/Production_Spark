def addTax(rate: Double)(amount: Double): Double = amount + amount * rate

val addAlbertaTax = addTax(0.05) _
val addOntarioTax = addTax(0.13) _

println(addAlbertaTax(200.0))
println(addOntarioTax(200.0))
