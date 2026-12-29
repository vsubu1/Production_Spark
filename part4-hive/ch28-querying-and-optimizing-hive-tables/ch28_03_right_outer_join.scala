spark.sql("""
  SELECT d.dept_name, e.name
  FROM employees e
  RIGHT OUTER JOIN departments d ON e.dept_id = d.dept_id
  ORDER BY d.dept_name, e.name
""").show()
