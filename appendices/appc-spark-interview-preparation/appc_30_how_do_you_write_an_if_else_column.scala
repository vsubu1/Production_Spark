orders.select($"order_id", $"amount",
  when($"amount" >= 50, "High").when($"amount" >= 30, "Medium").otherwise("Low").as("level")).show()
