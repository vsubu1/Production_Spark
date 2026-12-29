sealed trait Payment
case class Card(last4: String) extends Payment
case class GiftCard(balance: Double) extends Payment
case object Cash extends Payment

def describe(p: Payment): String = p match {
  case Card(last4)       => s"card ending $last4"
  case GiftCard(balance) => s"gift card with $balance left"
  case Cash              => "cash"
}

println(describe(GiftCard(25.0)))
