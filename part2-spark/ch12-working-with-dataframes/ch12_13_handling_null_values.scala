orders.na.fill(Map("city" -> "Unknown", "amount" -> 0.0))
  .select("order_id", "city", "amount").show()
