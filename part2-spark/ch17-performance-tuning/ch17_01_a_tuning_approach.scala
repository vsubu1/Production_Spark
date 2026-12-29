import org.apache.spark.sql.functions._

val orders = spark.range(0, 100000).select(
  $"id".as("order_id"),
  when($"id" % 10 < 8, "Toronto")
    .when($"id" % 10 === 8, "Calgary")
    .otherwise("Vancouver").as("city"),
  (($"id" % 50) + 10).cast("double").as("amount")
)

orders.groupBy("city").count().orderBy(desc("count")).show()
