val initials = udf((title: String) => title.split(" ").map(_.head).mkString)

orders.select($"title", initials($"title").as("code")).distinct().orderBy("title").show()
