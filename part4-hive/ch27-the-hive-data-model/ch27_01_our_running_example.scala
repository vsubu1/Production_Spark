spark.sql("USE bookstore_hr")

spark.sql("DROP TABLE IF EXISTS departments")
spark.sql("""
  CREATE TABLE departments (
    dept_id   INT,
    dept_name STRING,
    location  STRING
  )
  STORED AS PARQUET
""")

spark.sql("""
  INSERT INTO departments VALUES
    (100, 'Sales',     'Calgary'),
    (200, 'Warehouse', 'Edmonton'),
    (300, 'Finance',   'Toronto'),
    (400, 'Marketing', 'Vancouver')
""")

spark.sql("DROP TABLE IF EXISTS employees")
spark.sql("""
  CREATE TABLE employees (
    emp_id     INT,
    name       STRING,
    salary     DOUBLE,
    dept_id    INT,
    manager_id INT,
    country    STRING
  )
  STORED AS PARQUET
""")

spark.sql("""
  INSERT INTO employees VALUES
    (1, 'Anita', 72000, 100, NULL, 'CA'),
    (2, 'Ravi',  61000, 100, 1,    'CA'),
    (3, 'Lena',  58000, 200, 1,    'US'),
    (4, 'Omar',  54000, 200, 3,    'US'),
    (5, 'Mei',   66000, 300, 1,    'CA'),
    (6, 'Jonas', 49000, 500, 3,    'US')
""")

spark.sql("SELECT * FROM employees ORDER BY emp_id").show()
