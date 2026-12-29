salesDF
  .withColumn("row_number", row_number().over(byRegion))
  .withColumn("rank", rank().over(byRegion))
  .withColumn("dense_rank", dense_rank().over(byRegion))
  .orderBy(col("region").desc, col("row_number"))
  .show()
