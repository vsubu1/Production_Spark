val customers = Seq(("C1", "Priya"), ("C2", "Arjun"), ("C3", "Maria")).toDF("customer_id", "name")

orders.join(customers, Seq("customer_id"), "inner")
  .select("order_id", "name").orderBy("order_id").show()

orders.join(customers, Seq("customer_id"), "left")
  .select("order_id", "name").orderBy("order_id").show()
