Seq((1004, "C1", "Calgary", 40.0)).toDF("order_id", "customer_id", "city", "amount")
  .write.format("delta").mode("append").save(path)
