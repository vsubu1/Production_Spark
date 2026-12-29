object CountElements {
  def main(args: Array[String]): Unit = {
    val text = "aaabbcda"
    val counts = text.groupBy(identity).view.mapValues(_.length).toMap
    println(counts.toSeq.sorted)

    val numbers = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 5, 6, 3, 4, 5)
    println(numbers.groupMapReduce(identity)(_ => 1)(_ + _).toSeq.sorted)

    // Sum of the values in each group
    println(numbers.groupMapReduce(identity)(n => n)(_ + _).toSeq.sorted)
  }
}
