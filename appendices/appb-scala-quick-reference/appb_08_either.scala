def validateQuantity(qty: Int): Either[String, Int] =
  if (qty > 0) Right(qty) else Left(s"Invalid quantity: $qty")

println(validateQuantity(2))
println(validateQuantity(-1))
