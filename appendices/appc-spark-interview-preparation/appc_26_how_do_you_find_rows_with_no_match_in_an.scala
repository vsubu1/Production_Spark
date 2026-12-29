orders.join(customers, Seq("customer_id"), "left_anti").select("order_id", "customer_id").show()
