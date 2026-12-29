val categorized = orders.withColumn("size",
  when($"amount" >= 100, "Large")
    .when($"amount" >= 50, "Medium")
    .when($"amount".isNotNull, "Small")
    .otherwise("Unknown")
)

categorized.select("order_id", "amount", "size").show()
