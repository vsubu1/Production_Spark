employees.where((F.col("country") == "CA") & (F.col("salary") >= 65000)) \
    .select("name", "salary").show()
