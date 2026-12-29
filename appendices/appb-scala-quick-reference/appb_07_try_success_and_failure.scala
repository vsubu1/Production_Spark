import scala.util.{Try, Success, Failure}

def parsePrice(text: String): Try[Double] = Try(text.toDouble)

List("45.50", "abc").foreach { text =>
  parsePrice(text) match {
    case Success(price) => println(s"Parsed price: $price")
    case Failure(error) => println(s"Could not parse '$text': ${error.getClass.getSimpleName}")
  }
}
