employees.join(departments, on="dept_id", how="inner") \
    .select("name", "dept_name", "location").orderBy("name").show()

employees.join(departments, on="dept_id", how="left_anti").select("name", "dept_id").show()

departments.join(employees, on="dept_id", how="left_anti").show()
