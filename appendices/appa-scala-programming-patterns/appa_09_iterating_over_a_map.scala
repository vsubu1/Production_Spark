object PrintMap {
  def main(args: Array[String]): Unit = {
    val stock = Map("Spark Guide" -> 5, "Scala Basics" -> 2, "Hive Handbook" -> 3)

    stock.foreach(println)

    for ((title, copies) <- stock)
      println(s"$title => $copies")

    stock.foreach { case (title, copies) => println(s"$title has $copies copies") }
  }
}
