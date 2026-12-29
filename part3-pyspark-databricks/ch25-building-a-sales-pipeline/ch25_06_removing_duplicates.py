latest_first = Window.partitionBy("order_id").orderBy(F.col("order_ts").desc())

deduped_orders = (valid_orders
    .withColumn("rn", F.row_number().over(latest_first))
    .where(F.col("rn") == 1)
    .drop("rn"))

print(f"Before: {valid_orders.count()}, after: {deduped_orders.count()}")
deduped_orders.where(F.col("order_id").isin(1002, 1006)) \
    .select("order_id", "order_ts", "quantity").orderBy("order_id").show()
