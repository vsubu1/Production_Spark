object Multiply {
  def main(args: Array[String]): Unit = {
    val nums = (1 to 10).toList

    println(for (n <- nums) yield n * 2)
    println(nums.map(_ * 2))
    println(nums.sum)
    println(nums.map(_.toLong).product)
  }
}
