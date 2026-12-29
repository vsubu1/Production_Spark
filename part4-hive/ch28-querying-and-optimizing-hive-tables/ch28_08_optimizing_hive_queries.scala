spark.sql("ANALYZE TABLE employees COMPUTE STATISTICS")
spark.sql("ANALYZE TABLE employees COMPUTE STATISTICS FOR COLUMNS dept_id, salary")

spark.sql("DESCRIBE EXTENDED employees")
  .where($"col_name" === "Statistics")
  .select("data_type")
  .show(false)
