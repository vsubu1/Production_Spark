class Book(val title: String, val price: Double)

object Book {
  def apply(title: String, price: Double): Book = new Book(title, price)

  def unapply(book: Book): Option[(String, Double)] = Some((book.title, book.price))
}

val book = Book("Spark Guide", 50.0)

val Book(title, price) = book
println(s"Title: $title, Price: $price")

book match {
  case Book(t, p) if p > 40 => println(s"$t is a premium book")
  case Book(t, _)           => println(s"$t is a regular book")
}
