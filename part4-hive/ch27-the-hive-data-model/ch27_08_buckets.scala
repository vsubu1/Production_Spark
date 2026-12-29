spark.sql("DROP TABLE IF EXISTS employees_bucketed")
spark.sql("""
  CREATE TABLE employees_bucketed (
    emp_id INT, name STRING, salary DOUBLE, dept_id INT, manager_id INT, country STRING
  )
  CLUSTERED BY (emp_id) INTO 4 BUCKETS
  STORED AS PARQUET
""")

spark.sql("INSERT OVERWRITE TABLE employees_bucketed SELECT * FROM employees")

spark.sql("DESCRIBE FORMATTED employees_bucketed")
  .where($"col_name".isin("Num Buckets", "Bucket Columns"))
  .show()
