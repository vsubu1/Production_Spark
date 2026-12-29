orders.where($"amount" > 50).groupBy("city").agg(sum("amount")).explain()
