class Book(val title: String)
class Novel(title: String) extends Book(title)

def addFirst[T >: Novel](item: T, items: List[Novel]): List[T] = item :: items

val shelf: List[Book] = addFirst(new Book("Spark Guide"), List(new Novel("Maple Tales")))
println(shelf.map(_.title))
