import scala.annotation.tailrec

object TailRecursion {
  @tailrec
  def factorial(n: Int, acc: Long = 1L): Long =
    if (n <= 1) acc
    else factorial(n - 1, n * acc)

  @tailrec
  def sumTo(n: Int, acc: Long = 0L): Long =
    if (n == 0) acc
    else sumTo(n - 1, acc + n)

  def main(args: Array[String]): Unit = {
    println(factorial(5))
    println(sumTo(5))
    println(sumTo(1000000))

    // The same results without writing recursion yourself
    println((1 to 5).map(_.toLong).product)
    println((1 to 5).sum)
  }
}
