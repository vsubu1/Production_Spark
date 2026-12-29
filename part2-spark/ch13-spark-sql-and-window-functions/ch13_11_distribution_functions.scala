salesDF
  .withColumn("percent_rank", percent_rank().over(byRegion))
  .withColumn("cume_dist", round(cume_dist().over(byRegion), 2))
  .orderBy(col("region").desc, col("amount").desc, col("rep"))
  .show()
