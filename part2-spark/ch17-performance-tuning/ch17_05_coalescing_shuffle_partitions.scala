val byCity = orders.groupBy("city").agg(sum("amount"))

byCity.collect()     // run the query, so AQE can adapt the plan

println(s"Partitions after AQE: ${byCity.rdd.getNumPartitions}")
