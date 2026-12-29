val orderAmounts = List(45.0, 120.0, 30.0, 150.0)

for (amount <- orderAmounts if amount > 100) {
  println(s"Free shipping for order of $amount")
}
