class Book(val title: String, val price: Double)
class Novel(title: String, price: Double) extends Book(title, price)

def cheapest[T <: Book](items: List[T]): T = items.minBy(_.price)

println(cheapest(List(new Novel("Maple Tales", 15.0), new Novel("Prairie Nights", 22.0))).title)
