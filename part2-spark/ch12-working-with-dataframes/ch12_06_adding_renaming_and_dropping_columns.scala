orders.select(
  $"order_id",
  upper($"book").as("book_upper"),
  ($"quantity" * 2).as("double_quantity")
).show(3)
