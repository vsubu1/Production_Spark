spark.sql("DROP TABLE IF EXISTS employees_by_country")
spark.sql("""
  CREATE TABLE employees_by_country (
    emp_id INT, name STRING, salary DOUBLE, dept_id INT, manager_id INT
  )
  PARTITIONED BY (country STRING)
  STORED AS PARQUET
""")
