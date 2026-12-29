trait Summary[T] { def summarize(x: T): String }

case class Book(title: String, price: Double)

implicit val bookSummary: Summary[Book] = (b: Book) => s"${b.title} (${b.price})"
implicit val intSummary: Summary[Int] = (n: Int) => s"$n items"

def describe[T](x: T)(implicit s: Summary[T]): String = s.summarize(x)

println(describe(Book("Spark Guide", 50.0)))
println(describe(3))
