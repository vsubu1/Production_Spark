// Start the shell with the Kafka package from Section 20.4, and a broker on localhost:9092
import org.apache.spark.sql.functions._
import org.apache.spark.sql.types._
import org.apache.spark.sql.streaming.Trigger

val bootstrap = "localhost:9092"

// Five order events, as JSON text; the key is the city
val firstOrders = Seq(
  ("Calgary", """{"order_id":1001,"city":"Calgary","amount":50.0,"order_time":"2026-09-26T10:01:00"}"""),
  ("Toronto", """{"order_id":1002,"city":"Toronto","amount":70.0,"order_time":"2026-09-26T10:02:00"}"""),
  ("Calgary", """{"order_id":1003,"city":"Calgary","amount":40.0,"order_time":"2026-09-26T10:03:00"}"""),
  ("Vancouver", """{"order_id":1004,"city":"Vancouver","amount":30.0,"order_time":"2026-09-26T10:04:00"}"""),
  ("Toronto", """{"order_id":1005,"city":"Toronto","amount":80.0,"order_time":"2026-09-26T10:06:00"}""")
).toDF("key", "value")

firstOrders.write
  .format("kafka")
  .option("kafka.bootstrap.servers", bootstrap)
  .option("topic", "orders")
  .save()

println("Sent 5 messages to the orders topic")
