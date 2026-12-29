val bookCode = udf((title: String) =>
  if (title == null) null
  else title.split(" ").map(_.take(2).toUpperCase).mkString("-")
)

orders.select($"book", bookCode($"book").as("code")).distinct().orderBy("book").show()
