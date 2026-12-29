spark.sql("""
  SELECT id, name, course
  FROM (
    SELECT *, ROW_NUMBER() OVER (PARTITION BY id, name ORDER BY course) AS row_num
    FROM enrollments
  ) t
  WHERE row_num > 1
""").show()
