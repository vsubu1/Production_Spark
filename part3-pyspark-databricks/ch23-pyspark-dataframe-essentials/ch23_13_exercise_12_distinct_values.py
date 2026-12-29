employees.select("country").distinct().orderBy("country").show()

print(employees.select(F.countDistinct("dept_id")).first()[0])
