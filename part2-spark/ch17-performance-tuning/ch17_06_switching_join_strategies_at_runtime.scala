val cities = Seq(("Toronto", "ON"), ("Calgary", "AB"), ("Vancouver", "BC")).toDF("city", "province")

val joined = orders.join(cities, "city")

println(joined.queryExecution.executedPlan.getClass.getSimpleName)
