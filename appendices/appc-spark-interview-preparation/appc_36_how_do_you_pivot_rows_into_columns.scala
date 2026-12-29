orders.groupBy("city").pivot("title", Seq("Maple Tales", "Scala Basics", "Spark Guide"))
  .sum("qty").na.fill(0).orderBy("city").show()
