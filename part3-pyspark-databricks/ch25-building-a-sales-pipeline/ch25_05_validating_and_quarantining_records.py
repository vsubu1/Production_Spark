checks = F.array_compact(F.array(
    F.when(F.col("order_id").isNull(), F.lit("invalid order_id")),
    F.when(F.col("order_ts").isNull(), F.lit("invalid timestamp")),
    F.when(F.col("customer_id").isNull() | (F.trim("customer_id") == ""), F.lit("missing customer_id")),
    F.when(F.col("unit_price").isNull(), F.lit("invalid unit_price")),
    F.when(F.col("quantity").isNull() | (F.col("quantity") <= 0), F.lit("invalid quantity"))
))

validated = typed_orders.withColumn("errors", checks)

valid_orders = validated.where(F.size("errors") == 0).drop("errors")
quarantine = validated.where(F.size("errors") > 0)

quarantine.write.mode("overwrite").format(FORMAT).save(f"{silver}/orders_quarantine")

print(f"Valid: {valid_orders.count()}, quarantined: {quarantine.count()}")
quarantine.select("order_id", "customer_id", "quantity", "unit_price", "errors").show(truncate=False)
