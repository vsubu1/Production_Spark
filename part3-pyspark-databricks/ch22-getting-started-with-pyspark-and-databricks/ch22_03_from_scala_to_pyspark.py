from pyspark.sql import functions as F

orders = spark.createDataFrame(
    [(1001, "Calgary", "Spark Guide", 50.0),
     (1002, "Toronto", "Scala Basics", 70.0),
     (1003, "Calgary", "Hive Handbook", 40.0),
     (1004, "Toronto", "Spark Guide", 150.0)],
    ["order_id", "city", "book", "amount"])

result = (orders
          .where((F.col("city") == "Toronto") & (F.col("amount") > 60))
          .withColumn("amount_with_tax", F.round(F.col("amount") * 1.05, 2))
          .select("order_id", "book", "amount_with_tax"))

result.show()
