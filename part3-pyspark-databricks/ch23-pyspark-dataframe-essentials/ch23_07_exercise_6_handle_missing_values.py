print(employees.dropna(subset=["salary"]).count())

employees.fillna({"email": "not provided"}).select("name", "email").show(truncate=False)
