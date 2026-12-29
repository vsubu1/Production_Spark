val byCustomer = Window.partitionBy("customer_id").orderBy($"amount".desc, $"order_id")

orders.withColumn("rn", row_number().over(byCustomer))
  .where($"rn" === 1).drop("rn")
  .select("customer_id", "order_id", "amount").orderBy("customer_id").show()
