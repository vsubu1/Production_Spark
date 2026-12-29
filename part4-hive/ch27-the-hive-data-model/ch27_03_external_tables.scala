import java.io.File

Seq((9, "Sara", 63000.0, 100, 1, "CA"))
  .toDF("emp_id", "name", "salary", "dept_id", "manager_id", "country")
  .write.mode("overwrite").parquet("/tmp/bookstore/hr/external_employees")

spark.sql("DROP TABLE IF EXISTS employees_ext")
spark.sql("""
  CREATE EXTERNAL TABLE employees_ext (
    emp_id INT, name STRING, salary DOUBLE, dept_id INT, manager_id INT, country STRING
  )
  STORED AS PARQUET
  LOCATION '/tmp/bookstore/hr/external_employees'
""")

spark.sql("SELECT name, salary FROM employees_ext").show()

spark.sql("DROP TABLE employees_ext")

println(s"Files still exist: ${new File("/tmp/bookstore/hr/external_employees").exists}")
