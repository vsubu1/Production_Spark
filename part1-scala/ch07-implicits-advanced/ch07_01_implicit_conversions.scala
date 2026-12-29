import scala.language.implicitConversions

case class Price(dollars: Int, cents: Int)

implicit def priceToDouble(p: Price): Double = p.dollars + p.cents / 100.0

val price = Price(45, 99)
val amount: Double = price

println(amount)
