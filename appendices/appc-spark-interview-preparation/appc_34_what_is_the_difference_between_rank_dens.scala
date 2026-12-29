val byAmount = Window.orderBy($"amount".desc)

orders.select($"order_id", $"amount",
  rank().over(byAmount).as("rank"),
  dense_rank().over(byAmount).as("dense_rank"),
  row_number().over(Window.orderBy($"amount".desc, $"order_id")).as("row_number")).show()
