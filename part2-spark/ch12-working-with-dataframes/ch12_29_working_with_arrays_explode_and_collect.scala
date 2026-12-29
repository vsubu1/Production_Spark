val webOrders = Seq(
  (2001, Seq("Spark Guide", "Scala Basics")),
  (2002, Seq("Hive Handbook")),
  (2003, Seq.empty[String])
).toDF("order_id", "books")

webOrders.select($"order_id", explode($"books").as("book")).show()
