val renamed = orders
  .withColumnRenamed("book", "title")
  .drop("quantity", "order_date")

println(renamed.columns.mkString(", "))
