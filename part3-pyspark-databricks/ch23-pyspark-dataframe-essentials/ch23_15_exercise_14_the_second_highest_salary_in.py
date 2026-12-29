by_dept = Window.partitionBy("dept_id").orderBy(F.col("salary").desc())

employees.withColumn("rank", F.dense_rank().over(by_dept)) \
    .where(F.col("rank") == 2) \
    .select("dept_id", "name", "salary").show()
