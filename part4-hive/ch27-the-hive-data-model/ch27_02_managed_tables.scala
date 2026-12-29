import java.nio.file.{Files, Paths}

Files.createDirectories(Paths.get("/tmp/bookstore/hr"))
Files.write(Paths.get("/tmp/bookstore/hr/new_employees.csv"),
  "7,Priya,57000,300,5,CA\n8,Tomas,52000,200,3,US\n".getBytes)

spark.sql("DROP TABLE IF EXISTS employees_text")
spark.sql("""
  CREATE TABLE employees_text (
    emp_id INT, name STRING, salary DOUBLE, dept_id INT, manager_id INT, country STRING
  )
  ROW FORMAT DELIMITED FIELDS TERMINATED BY ','
  STORED AS TEXTFILE
""")

spark.sql("LOAD DATA LOCAL INPATH '/tmp/bookstore/hr/new_employees.csv' INTO TABLE employees_text")

spark.sql("SELECT * FROM employees_text").show()
