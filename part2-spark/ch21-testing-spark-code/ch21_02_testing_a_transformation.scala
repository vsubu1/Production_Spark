val taxInput = Seq((1001, 19.99)).toDF("order_id", "amount")
val taxResult = OrderTransforms.addTax(taxInput).select("amount_with_tax").as[Double].collect()
assert(taxResult.sameElements(Array(20.99)))

val cityInput = Seq(
  (1001, "Calgary", 50.0),
  (1002, null, 35.0),
  (1003, "Calgary", 40.0)
).toDF("order_id", "city", "amount")

val cityResult = OrderTransforms.salesByCity(cityInput).collect()
assert(cityResult.length == 1)
assert(cityResult.head.getAs[Double]("total_sales") == 90.0)

println("All tests passed")
