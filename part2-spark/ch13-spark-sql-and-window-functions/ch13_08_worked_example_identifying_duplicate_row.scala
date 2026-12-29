Seq(
  (1, "Anita", "Hadoop"),
  (2, "Ravi",  "Java"),
  (3, "Lena",  "Mainframe"),
  (2, "Ravi",  "Python")
).toDF("id", "name", "course").createOrReplaceTempView("enrollments")
