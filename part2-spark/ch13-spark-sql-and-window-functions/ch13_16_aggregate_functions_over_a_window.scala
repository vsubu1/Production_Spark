val daily = Seq(
  ("2026-09-01", 120.0), ("2026-09-02", 50.0), ("2026-09-03", 190.0),
  ("2026-09-04", 35.0), ("2026-09-05", 100.0)
).toDF("day", "sales")

val runningFrame = Window.orderBy("day")
  .rowsBetween(Window.unboundedPreceding, Window.currentRow)

val movingFrame = Window.orderBy("day").rowsBetween(-2, Window.currentRow)

daily
  .withColumn("running_total", sum("sales").over(runningFrame))
  .withColumn("moving_avg_3d", round(avg("sales").over(movingFrame), 2))
  .show()
