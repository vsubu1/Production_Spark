val baskets = Seq((1, Seq("Spark Guide", "Maple Tales")), (2, Seq("Scala Basics")))
  .toDF("basket_id", "titles")
baskets.select($"basket_id", explode($"titles").as("title")).show()
