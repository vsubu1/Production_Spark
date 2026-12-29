employees.withColumn("company", F.lit("Maple Books")).select("name", "company").show(3)
