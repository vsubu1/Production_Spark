customers.join(orders, Seq("customer_id"), "left_semi").orderBy("customer_id").show()
customers.join(orders, Seq("customer_id"), "left_anti").show()
