val withTax = orders
  .withColumn("amount_with_gst", round($"amount" * 1.05, 2))
  .withColumn("currency", lit("CAD"))

withTax.select("order_id", "amount", "amount_with_gst", "currency").show(3)
