orders.select($"order_id",
  coalesce($"amount", $"quantity" * 25.0).as("amount_filled"))
  .where($"order_id" === 1007).show()
