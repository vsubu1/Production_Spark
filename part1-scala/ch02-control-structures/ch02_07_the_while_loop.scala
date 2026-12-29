var stock = 10
var ordersFulfilled = 0

while (stock >= 3) {
  stock -= 3
  ordersFulfilled += 1
}

println(s"Orders fulfilled: $ordersFulfilled, Copies left: $stock")
