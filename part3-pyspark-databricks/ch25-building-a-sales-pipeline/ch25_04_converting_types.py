typed_orders = bronze_orders.select(
    F.col("order_id").try_cast("int").alias("order_id"),
    F.try_to_timestamp("order_ts", F.lit("yyyy-MM-dd HH:mm:ss")).alias("order_ts"),
    F.col("customer_id"),
    F.col("book_id"),
    F.col("quantity").try_cast("int").alias("quantity"),
    F.col("unit_price").try_cast("decimal(10,2)").alias("unit_price"),
    "_source_file", "_batch_id")

typed_orders.where(F.col("order_id") == 1007) \
    .select("order_id", "order_ts", "quantity", "unit_price", "_source_file").show()
