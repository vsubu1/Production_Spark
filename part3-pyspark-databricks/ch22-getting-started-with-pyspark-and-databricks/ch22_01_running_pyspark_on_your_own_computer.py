df = spark.range(1, 6).withColumnRenamed("id", "number")
df.show()
print(df.count())
