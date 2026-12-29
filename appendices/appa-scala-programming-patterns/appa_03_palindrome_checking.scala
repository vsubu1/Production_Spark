object Palindrome {
  def isPalindrome(s: String): Boolean = {
    var left = 0
    var right = s.length - 1
    while (left < right) {
      if (s.charAt(left) != s.charAt(right)) return false
      left += 1
      right -= 1
    }
    true
  }

  def main(args: Array[String]): Unit = {
    println(isPalindrome("abcdcba"))
    println(isPalindrome("abcd"))

    // The idiomatic one-line version
    println("abccba" == "abccba".reverse)
  }
}
