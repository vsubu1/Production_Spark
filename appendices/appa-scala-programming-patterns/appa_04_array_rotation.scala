object RotateArray {
  def rotateLeft(arr: Array[Int], n: Int): Array[Int] = {
    val k = n % arr.length
    arr.drop(k) ++ arr.take(k)
  }

  def main(args: Array[String]): Unit = {
    val arr = Array(1, 2, 3, 4, 5, 6, 7, 8)
    println(rotateLeft(arr, 5).mkString(","))
    println(rotateLeft(arr, 13).mkString(","))
  }
}
