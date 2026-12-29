// A batch read of a time range, for example to rebuild one day's report
val dayOfOrders = spark.read
  .format("kafka")
  .option("kafka.bootstrap.servers", bootstrap)
  .option("subscribe", "orders")
  .option("startingOffsets", "earliest")
  .option("endingOffsets", "latest")
  .load()
  .select(from_json($"value".cast("string"), orderSchema).as("order"))
  .select("order.*")
  .filter($"order_id".isNotNull)
  .dropDuplicates("order_id")

dayOfOrders.agg(count("*").as("orders"), sum("amount").as("sales")).show()
