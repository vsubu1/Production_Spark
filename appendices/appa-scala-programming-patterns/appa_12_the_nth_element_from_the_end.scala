object NthFromEnd {
  def main(args: Array[String]): Unit = {
    val list = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    val n = 3

    println(list.takeRight(n).head)
    println(list(list.length - n))
  }
}
