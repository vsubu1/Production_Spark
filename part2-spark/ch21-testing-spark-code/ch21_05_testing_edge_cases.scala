val emptyOrders = Seq.empty[(Int, String, Double)].toDF("order_id", "city", "amount")

println(OrderTransforms.salesByCity(emptyOrders).count())
