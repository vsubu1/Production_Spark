spark.sql("""
  SELECT d.dept_id, d.dept_name
  FROM departments d
  LEFT SEMI JOIN employees e ON d.dept_id = e.dept_id
  ORDER BY d.dept_id
""").show()
