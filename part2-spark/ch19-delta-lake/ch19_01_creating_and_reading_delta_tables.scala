val orders = Seq(
  (1001, "C1", "Calgary", 50.0),
  (1002, "C2", "Toronto", 70.0),
  (1003, "C3", "Vancouver", 50.0)
).toDF("order_id", "customer_id", "city", "amount")

val path = "/tmp/bookstore/delta/orders"

orders.write.format("delta").mode("overwrite").save(path)

spark.read.format("delta").load(path).orderBy("order_id").show()
