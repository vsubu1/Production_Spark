orders.where($"amount" > 45 && $"city" === "Toronto").select("order_id", "amount").show()
orders.filter("amount > 45 AND city = 'Toronto'").select("order_id", "amount").show()
