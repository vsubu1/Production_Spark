val numbers = spark.range(0, 1000, 1, 4)
println(numbers.repartition(8).rdd.getNumPartitions)
println(numbers.coalesce(2).rdd.getNumPartitions)
