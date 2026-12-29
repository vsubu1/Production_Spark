val orderSchema = new StructType()
  .add("order_id", IntegerType)
  .add("city", StringType)
  .add("amount", DoubleType)
  .add("order_time", TimestampType)

val ordersStream = spark.readStream
  .schema(orderSchema)
  .json(inputDir + "/*")

println(ordersStream.isStreaming)
