val o = orders.dropDuplicates().select("order_id", "customer_id")
val c = customers.select("customer_id", "name")

o.join(c, Seq("customer_id"), "left").orderBy("order_id").show()
o.join(c, Seq("customer_id"), "full").orderBy("customer_id", "order_id").show()
