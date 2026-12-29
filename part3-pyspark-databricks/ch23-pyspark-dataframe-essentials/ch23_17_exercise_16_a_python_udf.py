from pyspark.sql.types import StringType

@F.udf(returnType=StringType())
def employee_code(name, emp_id):
    if name is None:
        return None
    return f"{name[:3].upper()}-{emp_id}"

employees.select("name", employee_code("name", "emp_id").alias("code")).show(3)
