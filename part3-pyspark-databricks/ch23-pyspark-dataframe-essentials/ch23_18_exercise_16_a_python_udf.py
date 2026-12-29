employees.select(
    "name",
    F.concat_ws("-", F.upper(F.substring("name", 1, 3)), F.col("emp_id").cast("string")).alias("code")
).show(3)
