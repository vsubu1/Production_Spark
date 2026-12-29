val cityProvince = Seq(("Calgary", "AB"), ("Toronto", "ON"), ("Edmonton", "AB"))
  .toDF("city", "province")

val joined = orders.join(broadcast(cityProvince), "city")
println(joined.queryExecution.executedPlan.toString.contains("BroadcastHashJoin"))
