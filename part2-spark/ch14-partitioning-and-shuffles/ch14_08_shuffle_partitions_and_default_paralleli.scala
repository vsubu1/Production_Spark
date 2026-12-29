spark.conf.set("spark.sql.adaptive.enabled", "false")

val cityTotals = orders.groupBy("city").sum("amount")
println(s"Default: ${cityTotals.rdd.getNumPartitions}")

spark.conf.set("spark.sql.shuffle.partitions", "8")
println(s"After the change: ${orders.groupBy("city").sum("amount").rdd.getNumPartitions}")

spark.conf.set("spark.sql.shuffle.partitions", "200")
spark.conf.set("spark.sql.adaptive.enabled", "true")
