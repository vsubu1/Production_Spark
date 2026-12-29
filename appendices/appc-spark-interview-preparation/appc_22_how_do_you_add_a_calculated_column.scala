orders.withColumn("unit_price", round($"amount" / $"qty", 2))
  .select("order_id", "qty", "amount", "unit_price").show()
