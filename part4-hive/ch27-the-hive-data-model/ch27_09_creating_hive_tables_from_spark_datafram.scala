val salaryBands = spark.table("employees")
  .selectExpr("dept_id", "CASE WHEN salary >= 60000 THEN 'High' ELSE 'Standard' END AS band")
  .groupBy("dept_id", "band").count()

salaryBands.write.mode("overwrite").format("parquet").saveAsTable("salary_bands")

spark.sql("SELECT * FROM salary_bands ORDER BY dept_id, band").show()
