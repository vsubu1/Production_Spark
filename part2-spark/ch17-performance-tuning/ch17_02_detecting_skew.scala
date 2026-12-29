spark.conf.set("spark.sql.adaptive.enabled", "false")

orders.repartition(8, $"city")
  .groupBy(spark_partition_id().as("partition"))
  .count()
  .orderBy(desc("count"))
  .show()

spark.conf.set("spark.sql.adaptive.enabled", "true")
