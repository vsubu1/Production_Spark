import org.apache.spark.sql.functions._

numbersDF
  .withColumn("partition", spark_partition_id())
  .groupBy("partition")
  .agg(collect_list("number").as("numbers"))
  .orderBy("partition")
  .show()
