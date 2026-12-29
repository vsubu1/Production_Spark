trait Priced {
  def price: Double
  def priceWithTax: Double = price * 1.05
}

trait Shippable {
  def weightKg: Double
  def shippingCost: Double = if (weightKg > 1) 12.0 else 6.0
}

class PrintedBook(val title: String, val price: Double, val weightKg: Double)
  extends Priced with Shippable

class EBook(val title: String, val price: Double) extends Priced

val book = new PrintedBook("Spark Guide", 50.0, 1.2)
val ebook = new EBook("Scala Basics", 20.0)

println(s"${book.title}: ${book.priceWithTax}, shipping ${book.shippingCost}")
println(s"${ebook.title}: ${ebook.priceWithTax}")
