val calgaryStock = Map("Scala Basics" -> 10, "Spark Guide" -> 5, "Hive Handbook" -> 2)
val torontoStock = Map("Spark Guide" -> 7, "Hive Handbook" -> 4, "Kafka Primer" -> 9)

val commonBooks = calgaryStock.keySet.intersect(torontoStock.keySet)

for (book <- commonBooks.toList.sorted) {
  val total = calgaryStock(book) + torontoStock(book)
  println(s"$book: $total copies in total")
}
