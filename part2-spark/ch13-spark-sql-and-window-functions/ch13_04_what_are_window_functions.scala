import org.apache.spark.sql.expressions.Window
import org.apache.spark.sql.functions._

val byRegion = Window.partitionBy("region").orderBy(col("amount").desc)
