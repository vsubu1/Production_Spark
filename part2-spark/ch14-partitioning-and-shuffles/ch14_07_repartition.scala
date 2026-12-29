val orders = Seq(
  (1001, "Calgary", 50.0), (1002, "Toronto", 70.0), (1003, "Vancouver", 50.0),
  (1004, "Calgary", 40.0), (1005, "Toronto", 150.0), (1006, "Vancouver", 35.0)
).toDF("order_id", "city", "amount")

val byCity = orders.repartition(3, $"city")

byCity.withColumn("partition", spark_partition_id())
  .groupBy("partition")
  .agg(sort_array(collect_set("city")).as("cities"))
  .orderBy("partition")
  .show()
