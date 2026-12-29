cleanOrders.groupBy("city", "book")
  .agg(sum("quantity").as("books_sold"))
  .orderBy("city", "book")
  .show()
