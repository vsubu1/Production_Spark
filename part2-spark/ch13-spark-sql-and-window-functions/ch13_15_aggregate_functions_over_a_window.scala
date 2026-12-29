val wholePartition = Window.partitionBy("region")

salesDF
  .withColumn("region_total", sum("amount").over(wholePartition))
  .withColumn("share_pct", round($"amount" * 100 / $"region_total", 1))
  .withColumn("region_avg", round(avg("amount").over(wholePartition), 2))
  .orderBy(col("region").desc, col("amount").desc, col("rep"))
  .show()
