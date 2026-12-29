case class Currency(symbol: String)

def formatPrice(amount: Double)(implicit currency: Currency): String =
  s"${currency.symbol}$amount"

implicit val canadianDollar: Currency = Currency("CA$")

println(formatPrice(45.99))
println(formatPrice(120.0))
println(formatPrice(80.0)(Currency("US$")))
