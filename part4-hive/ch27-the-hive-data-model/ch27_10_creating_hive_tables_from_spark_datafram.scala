salaryBands.createOrReplaceTempView("salary_bands_view")

spark.sql("DROP TABLE IF EXISTS salary_bands_ctas")
spark.sql("CREATE TABLE salary_bands_ctas STORED AS PARQUET AS SELECT * FROM salary_bands_view")

spark.sql("""
  SELECT (SELECT COUNT(*) FROM salary_bands)      AS via_dataframe_api,
         (SELECT COUNT(*) FROM salary_bands_ctas) AS via_ctas
""").show()
