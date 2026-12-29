import scala.concurrent.{Await, Future}
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration._

def citySales(city: String): Double = {
  Thread.sleep(500)
  if (city == "Calgary") 1250.0 else 980.0
}

val calgaryFuture = Future(citySales("Calgary"))
val torontoFuture = Future(citySales("Toronto"))

val totalFuture = for {
  calgary <- calgaryFuture
  toronto <- torontoFuture
} yield calgary + toronto

val total = Await.result(totalFuture, 5.seconds)
println(s"Total sales: $total")
