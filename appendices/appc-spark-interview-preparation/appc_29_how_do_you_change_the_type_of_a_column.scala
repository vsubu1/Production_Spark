val raw = Seq(("1001", "50.00"), ("1002", "n/a")).toDF("order_id", "amount")

raw.select($"order_id".cast("int"), $"amount".try_cast("double").as("amount")).show()
