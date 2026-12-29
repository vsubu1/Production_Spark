val ordersDF = Seq(
  (1001, "Calgary", 50.0), (1002, "Toronto", 70.0), (1003, "Toronto", 150.0)
).toDF("order_id", "city", "amount")

ordersDF.cache()
ordersDF.count()    // the first action fills the cache

println(ordersDF.storageLevel)

ordersDF.unpersist()
println(ordersDF.storageLevel)
