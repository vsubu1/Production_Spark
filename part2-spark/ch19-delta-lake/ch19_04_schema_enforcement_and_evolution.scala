val badOrders = Seq((1005, "C4", "Toronto", "150", "web"))
  .toDF("order_id", "customer_id", "city", "amount", "channel")

badOrders.write.format("delta").mode("append").save(path)
