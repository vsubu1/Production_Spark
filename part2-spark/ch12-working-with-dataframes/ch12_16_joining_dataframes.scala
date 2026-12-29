val orderDetails = orders.join(customers, Seq("customer_id"), "inner")

orderDetails.select("order_id", "customer_id", "name", "tier", "amount").orderBy("order_id").show()
