val citySummary = cleanOrders.groupBy("city").agg(
  count("*").as("orders"),
  sum("quantity").as("books_sold"),
  round(avg("amount"), 2).as("avg_amount"),
  max("amount").as("max_amount"),
  countDistinct("customer_id").as("customers")
)

citySummary.orderBy("city").show()
