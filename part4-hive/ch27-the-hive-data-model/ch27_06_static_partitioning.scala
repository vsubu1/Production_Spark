spark.sql("""
  INSERT OVERWRITE TABLE employees_by_country PARTITION (country = 'CA')
  SELECT emp_id, name, salary, dept_id, manager_id
  FROM employees
  WHERE country = 'CA'
""")

spark.sql("SHOW PARTITIONS employees_by_country").show()
