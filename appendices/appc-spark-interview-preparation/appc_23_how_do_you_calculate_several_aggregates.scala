orders.groupBy("city")
  .agg(count("*").as("orders"), sum("amount").as("revenue"), max("amount").as("largest"))
  .orderBy("city").show()
