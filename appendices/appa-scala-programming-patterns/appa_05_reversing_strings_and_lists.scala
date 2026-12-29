object Reverse {
  def reverseString(s: String): String =
    s.foldLeft("")((reversed, ch) => s"$ch$reversed")

  def main(args: Array[String]): Unit = {
    println(reverseString("abcdefgh"))
    println("abcdefgh".reverse)

    val words = List("abcd", "efgh", "lmnj")
    println(words.reverse)               // reverses the order of the list
    println(words.map(_.reverse))        // reverses each string in the list
  }
}
