print(employees.agg(F.max("salary")).first()[0])

by_salary = Window.orderBy(F.col("salary").desc())

employees.where(F.col("salary").isNotNull()) \
    .withColumn("rank", F.dense_rank().over(by_salary)) \
    .where(F.col("rank") == 2) \
    .select("name", "salary").show()
