class Book(val title: String)
class Novel(title: String) extends Book(title)
class Shelf[+A](val items: List[A])

def countItems(shelf: Shelf[Book]): Int = shelf.items.size

val novels: Shelf[Novel] = new Shelf(List(new Novel("Maple Tales"), new Novel("Prairie Nights")))
println(countItems(novels))
