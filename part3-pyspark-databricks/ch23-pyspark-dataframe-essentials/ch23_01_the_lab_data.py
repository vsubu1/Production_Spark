from pyspark.sql import functions as F
from pyspark.sql.window import Window

employees = spark.createDataFrame(
    [(1, "Anita", "anita@maplebooks.ca", 72000.0, 100, "CA", ["Scala", "Spark"]),
     (2, "Ravi",  "ravi@maplebooks.ca",  61000.0, 100, "CA", ["Python"]),
     (3, "Lena",  None,                  58000.0, 200, "US", ["SQL", "Python"]),
     (4, "Omar",  "omar@maplebooks.ca",  61000.0, 200, "US", []),
     (5, "Mei",   "mei@maplebooks.ca",   66000.0, 300, "CA", ["SQL"]),
     (6, "Jonas", "jonas@maplebooks.ca", None,    500, "US", ["Spark"])],
    "emp_id INT, name STRING, email STRING, salary DOUBLE, "
    "dept_id INT, country STRING, skills ARRAY<STRING>")

departments = spark.createDataFrame(
    [(100, "Sales", "Calgary"), (200, "Warehouse", "Edmonton"),
     (300, "Finance", "Toronto"), (400, "Marketing", "Vancouver")],
    ["dept_id", "dept_name", "location"])

employees.show(truncate=False)
