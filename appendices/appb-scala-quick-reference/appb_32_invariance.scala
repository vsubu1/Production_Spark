class Book(val title: String)
class Novel(title: String) extends Book(title)
class Basket[A](var item: A)

val novelBasket = new Basket(new Novel("Maple Tales"))
// val bookBasket: Basket[Book] = novelBasket   // does not compile: Basket is invariant
println(novelBasket.item.title)
