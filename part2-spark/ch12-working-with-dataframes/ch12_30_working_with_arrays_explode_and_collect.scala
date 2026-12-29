cleanOrders.groupBy("customer_id")
  .agg(sort_array(collect_set("book")).as("books"))
  .orderBy("customer_id")
  .show(false)
