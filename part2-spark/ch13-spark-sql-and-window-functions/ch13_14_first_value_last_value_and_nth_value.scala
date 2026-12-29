val wholeRegion = Window.partitionBy("region").orderBy(col("amount"), col("rep"))
  .rowsBetween(Window.unboundedPreceding, Window.unboundedFollowing)

salesDF
  .withColumn("lowest", first_value(col("amount")).over(wholeRegion))
  .withColumn("highest", last_value(col("amount")).over(wholeRegion))
  .withColumn("second_lowest", nth_value(col("amount"), 2).over(wholeRegion))
  .orderBy(col("region").desc, col("amount"), col("rep"))
  .show()
