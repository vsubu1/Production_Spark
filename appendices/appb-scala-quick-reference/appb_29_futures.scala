import scala.concurrent.{Await, Future}
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration._

val stockCheck = Future { Thread.sleep(50); 42 }
println(s"Books in stock: ${Await.result(stockCheck, 2.seconds)}")
