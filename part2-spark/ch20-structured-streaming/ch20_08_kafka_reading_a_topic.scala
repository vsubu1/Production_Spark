val orderSchema = new StructType()
  .add("order_id", IntegerType)
  .add("city", StringType)
  .add("amount", DoubleType)
  .add("order_time", TimestampType)

val rawOrders = spark.readStream
  .format("kafka")
  .option("kafka.bootstrap.servers", bootstrap)
  .option("subscribe", "orders")
  .option("startingOffsets", "earliest")
  .option("maxOffsetsPerTrigger", 100)
  .load()

// Each record arrives as bytes, with its topic, partition and offset
val orders = rawOrders.select(
  $"partition", $"offset",
  from_json($"value".cast("string"), orderSchema).as("order")
).select($"partition", $"offset", $"order.*")

def runOrders() = orders.writeStream
  .format("parquet")
  .outputMode("append")
  .option("checkpointLocation", "/tmp/bookstore/stream/checkpoints/kafka_orders")
  .trigger(Trigger.AvailableNow())
  .start("/tmp/bookstore/stream/kafka_orders")

val firstRun = runOrders()
firstRun.awaitTermination()

spark.read.parquet("/tmp/bookstore/stream/kafka_orders").orderBy("order_id").show()
