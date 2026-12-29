val monthly = Seq(
  ("2026-06", 1200.0), ("2026-07", 1500.0), ("2026-08", 1350.0), ("2026-09", 1800.0)
).toDF("month", "sales")

val byMonth = Window.orderBy("month")

monthly
  .withColumn("prev_sales", lag("sales", 1).over(byMonth))
  .withColumn("change", $"sales" - $"prev_sales")
  .withColumn("next_sales", lead("sales", 1).over(byMonth))
  .show()
