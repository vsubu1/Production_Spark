orders.select(
  $"book",
  lower($"book").as("lower"),
  length($"book").as("length"),
  substring($"book", 1, 5).as("first_five"),
  concat_ws(" - ", $"customer_id", $"book").as("label")
).show(3, false)
