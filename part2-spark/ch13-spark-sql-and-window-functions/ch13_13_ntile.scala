val byAmountAsc = Window.partitionBy("region").orderBy(col("amount"), col("rep"))

salesDF.withColumn("half", ntile(2).over(byAmountAsc))
  .orderBy(col("region").desc, col("amount"), col("rep"))
  .show()
