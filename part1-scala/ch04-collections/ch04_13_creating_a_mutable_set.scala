import scala.collection.mutable

val customers = mutable.SortedSet[String]()

customers += "Priya"
customers += "Arjun"
customers += "Maria"
customers += "Priya"

println(customers)
