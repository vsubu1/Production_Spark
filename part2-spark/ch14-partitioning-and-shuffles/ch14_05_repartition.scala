val repartitioned = numbersDF.repartition(2)

println(repartitioned.rdd.getNumPartitions)

repartitioned
  .withColumn("partition", spark_partition_id())
  .groupBy("partition")
  .agg(sort_array(collect_list("number")).as("numbers"))
  .orderBy("partition")
  .show(false)
