val newOrders = Seq((1005, "C4", "Toronto", 150.0, "web"))
  .toDF("order_id", "customer_id", "city", "amount", "channel")

newOrders.write.format("delta").mode("append").option("mergeSchema", "true").save(path)
