object SumList {
  def main(args: Array[String]): Unit = {
    val numbers = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 5, 6, 3, 4, 5)

    println(numbers.sum)
    println(numbers.reduce(_ + _))
    println(numbers.fold(0)(_ + _))
    println(numbers.foldLeft(0)(_ + _))
    println(numbers.foldRight(0)((a, b) => if (a > b) a else b))
    println(List.empty[Int].fold(0)(_ + _))
  }
}
