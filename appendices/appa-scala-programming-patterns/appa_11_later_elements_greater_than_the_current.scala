object GreaterAfter {
  def main(args: Array[String]): Unit = {
    val a = Array(1, 2, 6, 2, 8, 4, 9, 5)

    for (i <- a.indices) {
      val greater = a.drop(i + 1).filter(_ > a(i))
      println(s"${a(i)}: ${greater.length} -> ${greater.mkString(",")}")
    }
  }
}
