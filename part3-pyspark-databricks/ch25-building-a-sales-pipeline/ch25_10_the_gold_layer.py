customer_value = (orders
    .groupBy("customer_id", "name", "tier")
    .agg(F.count("order_id").alias("orders"), F.sum("line_total").alias("total_spent"))
    .withColumn("share_pct",
                F.round(F.col("total_spent") * 100
                        / F.sum("total_spent").over(Window.partitionBy()), 1))
    .withColumn("rank", F.dense_rank().over(Window.orderBy(F.desc("total_spent"))))
    .orderBy("rank", "customer_id"))

customer_value.write.mode("overwrite").format(FORMAT).save(f"{gold}/customer_value")
customer_value.show()
