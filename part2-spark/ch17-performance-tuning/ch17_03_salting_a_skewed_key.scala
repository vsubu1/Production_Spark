val numSalts = 4

val salted = orders.withColumn("salt", pmod(hash($"order_id"), lit(numSalts)))

// Step 1: aggregate by city and salt, which splits Toronto into 4 groups
val partialTotals = salted.groupBy("city", "salt").agg(sum("amount").as("partial_sum"))

// Step 2: combine the partial sums into one total per city
val cityTotals = partialTotals.groupBy("city").agg(sum("partial_sum").as("total_sales"))

partialTotals.where($"city" === "Toronto").orderBy("salt").show()
cityTotals.orderBy("city").show()
