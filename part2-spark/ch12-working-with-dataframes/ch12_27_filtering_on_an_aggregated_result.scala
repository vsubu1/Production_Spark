cleanOrders.groupBy("city")
  .agg(sum("amount").as("total_sales"))
  .where($"total_sales" > 100)
  .show()
