val ordersAsDS = orders
  .select($"order_id".as("orderId"), $"customer", $"city", $"amount")
  .as[Order]

println(ordersAsDS.filter(_.amount < 40).first())
