val prices = Map("Scala Basics" -> 35.0, "Spark Guide" -> 50.0)

for ((title, price) <- prices) {
  println(s"$title costs $$$price")
}
