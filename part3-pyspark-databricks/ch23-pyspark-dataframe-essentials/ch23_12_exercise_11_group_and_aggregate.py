employees.groupBy("country").agg(
    F.count("*").alias("employees"),
    F.round(F.avg("salary"), 2).alias("avg_salary"),
    F.max("salary").alias("max_salary")
).orderBy("country").show()
