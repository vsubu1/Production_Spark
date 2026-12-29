val addressUpdates = Seq(
  ("C1", "12 Elm St, Calgary",     "2026-01-10"),
  ("C1", "88 Bow Trail, Calgary",  "2026-06-02"),
  ("C2", "5 King St, Toronto",     "2026-03-15"),
  ("C1", "3 River Rd, Canmore",    "2026-09-20"),
  ("C2", "5 King St, Toronto",     "2026-03-15")
).toDF("customer_id", "address", "updated_on")

val latestFirst = Window.partitionBy("customer_id").orderBy(col("updated_on").desc)

addressUpdates
  .withColumn("rn", row_number().over(latestFirst))
  .where($"rn" === 1)
  .drop("rn")
  .orderBy("customer_id")
  .show(false)
