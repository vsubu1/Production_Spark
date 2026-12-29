object FindLargest {
  def largest(arr: Array[Int]): Int =
    arr.reduceLeft((a, b) => if (a > b) a else b)

  def main(args: Array[String]): Unit = {
    val arr = Array(1, 2, 3, 4, 5, 9, 6, 7, 8)
    println(largest(arr))
    println(arr.max)
  }
}
