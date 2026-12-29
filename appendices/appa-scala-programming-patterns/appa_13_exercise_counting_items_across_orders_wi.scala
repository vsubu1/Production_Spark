import org.apache.spark.sql.functions._

val bills = Seq(
  (1, Seq("coffee", "muffin")),
  (2, Seq("coffee", "tea", "coffee")),
  (3, Seq("muffin"))
).toDF("bill_id", "items")

bills
  .select(explode($"items").as("item"))
  .groupBy("item")
  .count()
  .orderBy(desc("count"), asc("item"))
  .show()
