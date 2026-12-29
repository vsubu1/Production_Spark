spark.sql("""
  SELECT id, name, course, duplicate_count
  FROM (
    SELECT *, COUNT(*) OVER (PARTITION BY id, name) AS duplicate_count
    FROM enrollments
  ) t
  WHERE duplicate_count > 1
  ORDER BY course
""").show()
