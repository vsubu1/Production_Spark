orders.where($"city".isin("Calgary", "Vancouver") && $"book".like("Spark%"))
  .select("order_id", "city", "book").show()
