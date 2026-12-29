val orderLines = List("Scala Basics,Spark Guide", "Hive Handbook")

val books = orderLines.flatMap(line => line.split(","))

println(books)
