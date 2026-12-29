spark.sql("""
  SELECT e.emp_id, e.name, d.dept_name
  FROM employees e
  LEFT OUTER JOIN departments d ON e.dept_id = d.dept_id
  ORDER BY e.emp_id
""").show()
