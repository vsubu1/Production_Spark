dept_window = Window.partitionBy("dept_id")
dept_ordered = Window.partitionBy("dept_id").orderBy(F.col("salary").desc(), "name")

employees.where(F.col("salary").isNotNull()).select(
    "dept_id", "name", "salary",
    F.row_number().over(dept_ordered).alias("rank_in_dept"),
    F.round(F.avg("salary").over(dept_window), 2).alias("dept_avg"),
    F.round(F.col("salary") - F.avg("salary").over(dept_window), 2).alias("diff_from_avg"),
    F.lag("salary").over(dept_ordered).alias("next_higher_salary")
).orderBy("dept_id", "rank_in_dept").show()
