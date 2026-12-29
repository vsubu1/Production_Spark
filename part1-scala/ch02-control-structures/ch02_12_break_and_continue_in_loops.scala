import scala.util.control.Breaks._

val orderAmounts = List(45.0, 120.0, -10.0, 80.0)

breakable {
  for (amount <- orderAmounts) {
    if (amount < 0) {
      println(s"Invalid amount $amount found. Stopping.")
      break()
    }
    println(s"Processed order of $amount")
  }
}
