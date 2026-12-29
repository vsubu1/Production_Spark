import org.apache.spark.sql.DataFrame
import org.apache.spark.sql.functions._

object OrderTransforms {

  def addTax(orders: DataFrame): DataFrame =
    orders.withColumn("amount_with_tax", round(col("amount") * 1.05, 2))

  def salesByCity(orders: DataFrame): DataFrame =
    orders
      .where(col("city").isNotNull)
      .groupBy("city")
      .agg(sum("amount").as("total_sales"), count("*").as("orders"))
}
