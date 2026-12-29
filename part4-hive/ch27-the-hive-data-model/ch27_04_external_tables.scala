spark.sql("DESCRIBE FORMATTED employees")
  .where($"col_name".isin("Type", "Provider"))
  .show()
