def classify(stock: Any): String = stock match {
  case 0                => "out of stock"
  case n: Int if n < 5  => "low stock"
  case _: Int           => "in stock"
  case s: String        => s"unknown value: $s"
  case _                => "invalid"
}

println(classify(0))
println(classify(3))
println(classify("N/A"))
