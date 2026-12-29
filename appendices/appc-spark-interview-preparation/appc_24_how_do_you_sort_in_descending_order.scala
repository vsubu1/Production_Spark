orders.orderBy($"amount".desc, $"order_id").select("order_id", "amount").show()
