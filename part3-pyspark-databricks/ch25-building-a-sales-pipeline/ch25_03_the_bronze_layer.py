BATCH_ID = "2026-09-26"

def to_bronze(df, name):
    (df.withColumn("_source_file", F.col("_metadata.file_name"))
       .withColumn("_batch_id", F.lit(BATCH_ID))
       .write.mode("overwrite").format(FORMAT).save(f"{bronze}/{name}"))

to_bronze(spark.read.option("header", "true").csv(f"{landing}/orders.csv"), "orders")
to_bronze(spark.read.json(f"{landing}/customers.json"), "customers")
to_bronze(spark.read.option("header", "true").csv(f"{landing}/books.csv"), "books")

bronze_orders = spark.read.format(FORMAT).load(f"{bronze}/orders")
print(bronze_orders.count())
bronze_orders.printSchema()
