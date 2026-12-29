import scala.collection.mutable

val stock = mutable.Map("Scala Basics" -> 10, "Spark Guide" -> 5)

// add elements
stock += ("Hive Handbook" -> 8)
stock ++= Map("Kafka Primer" -> 3, "SQL Cookbook" -> 6)

// remove elements
stock -= "Kafka Primer"
stock --= List("SQL Cookbook")

// update an element
stock("Spark Guide") = 4

println(stock.toList.sorted)
