spark.sql("SET hive.exec.dynamic.partition = true")
spark.sql("SET hive.exec.dynamic.partition.mode = nonstrict")

spark.sql("""
  INSERT OVERWRITE TABLE employees_by_country PARTITION (country)
  SELECT emp_id, name, salary, dept_id, manager_id, country
  FROM employees
""")

spark.sql("SHOW PARTITIONS employees_by_country").show()
spark.sql("""
  SELECT country, COUNT(*) AS employees
  FROM employees_by_country
  GROUP BY country ORDER BY country
""").show()
