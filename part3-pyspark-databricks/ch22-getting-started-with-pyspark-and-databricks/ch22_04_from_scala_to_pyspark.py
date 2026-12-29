summary = orders.groupBy("city").agg(F.sum("amount").alias("total")).orderBy("city")
print(summary.toPandas())
