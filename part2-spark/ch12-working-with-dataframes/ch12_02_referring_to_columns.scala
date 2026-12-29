import org.apache.spark.sql.functions._

orders.select("book").show(2)
orders.select($"book").show(2)
orders.select(col("book")).show(2)
orders.select(orders("book")).show(2)
