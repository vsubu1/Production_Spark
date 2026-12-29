val coalesced = numbersDF.coalesce(2)

println(coalesced.rdd.getNumPartitions)

coalesced
  .withColumn("partition", spark_partition_id())
  .groupBy("partition")
  .agg(collect_list("number").as("numbers"))
  .orderBy("partition")
  .show(false)
