object Factorial {
  def factorial(n: Int): Long =
    if (n <= 1) 1L
    else n * factorial(n - 1)

  def main(args: Array[String]): Unit = {
    println(factorial(5))
    println(factorial(20))
  }
}
