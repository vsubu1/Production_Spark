val amount = 75.0

val shipping =
  if (amount > 100) 0.0
  else if (amount > 50) 4.99
  else 9.99

println(s"Order amount: $amount, Shipping: $shipping")
