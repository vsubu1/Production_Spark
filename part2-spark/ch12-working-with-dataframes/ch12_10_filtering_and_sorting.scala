orders
  .where($"city" === "Toronto" || $"amount" < 40)
  .orderBy($"amount".desc, $"order_id")
  .select("order_id", "city", "amount")
  .show()
