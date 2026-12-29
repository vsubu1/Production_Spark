case class Currency(code: String)
implicit val cad: Currency = Currency("CAD")

def label(amount: Double)(implicit currency: Currency): String = s"$amount ${currency.code}"
println(label(45.0))
