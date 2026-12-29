orders.where($"city".isNull || $"amount".isNull)
  .select("order_id", "city", "amount").show()
