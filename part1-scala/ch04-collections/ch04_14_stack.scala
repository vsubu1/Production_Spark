import scala.collection.mutable

val visitedPages = mutable.Stack[String]()

visitedPages.push("Home")
visitedPages.push("Programming Books")
visitedPages.push("Spark Guide")

println(s"Current page: ${visitedPages.top}")

visitedPages.pop()
println(s"After clicking Back: ${visitedPages.top}")
println(s"Pages in history: ${visitedPages.size}")
