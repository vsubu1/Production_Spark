lazy val catalog = {
  println("Loading the catalog...")
  List("Spark Guide", "Scala Basics")
}

println("Application started")
println(catalog.size)
println(catalog.head)
