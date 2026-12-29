import io.delta.tables.DeltaTable
import org.apache.spark.sql.functions._

val ordersTable = DeltaTable.forPath(spark, path)

// Correct the amount of order 1002
ordersTable.update(
  condition = expr("order_id = 1002"),
  set = Map("amount" -> lit(75.0))
)

// Remove the cancelled order 1003
ordersTable.delete(condition = expr("order_id = 1003"))

ordersTable.toDF.orderBy("order_id").show()
