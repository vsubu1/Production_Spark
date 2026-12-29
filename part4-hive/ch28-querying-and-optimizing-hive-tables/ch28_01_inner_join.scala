spark.sql("USE bookstore_hr")

spark.sql("""
  SELECT e.emp_id, e.name, d.dept_name, d.location
  FROM employees e
  JOIN departments d ON e.dept_id = d.dept_id
  ORDER BY e.emp_id
""").show()
