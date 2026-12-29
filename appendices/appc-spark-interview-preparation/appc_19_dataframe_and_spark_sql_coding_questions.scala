import org.apache.spark.sql.functions._
import org.apache.spark.sql.expressions.Window

val orders = Seq(
  (1001, "C1", "Calgary", "Spark Guide", 1, 50.0),
  (1002, "C2", "Toronto", "Scala Basics", 2, 70.0),
  (1003, "C3", "Calgary", "Maple Tales", 3, 45.0),
  (1004, "C2", "Toronto", "Spark Guide", 1, 50.0),
  (1005, "C4", "Edmonton", "Maple Tales", 1, 15.0)
).toDF("order_id", "customer_id", "city", "title", "qty", "amount")

orders.show()
