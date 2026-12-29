spark.udf.register("book_code", (title: String) =>
  title.split(" ").map(_.take(2).toUpperCase).mkString("-"))

spark.sql("SELECT book_code('Hive Handbook') AS code").show()
