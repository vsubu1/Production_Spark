val orderAmounts = List(45.0, 120.0, -10.0, 80.0)

for (amount <- orderAmounts if amount >= 0) {
  println(s"Processed order of $amount")
}
