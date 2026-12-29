case class Book(title: String, price: Double)
val books = List(Book("Spark Guide", 50.0), Book("Maple Tales", 15.0), Book("Scala Basics", 35.0))

println(books.sortBy(_.price).map(_.title))
println(books.sortWith(_.title > _.title).map(_.title))
