val query =
  """SELECT city, SUM(amount)
    |FROM orders
    |GROUP BY city""".stripMargin
println(query)
