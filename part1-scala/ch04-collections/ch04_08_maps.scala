val prices = Map(
  "Scala Basics" -> 35.0,
  "Spark Guide" -> 50.0,
  "Hive Handbook" -> 40.0
)

println(prices("Spark Guide"))
println(prices.getOrElse("Python Primer", 0.0))
println(prices.contains("Hive Handbook"))
println(prices.keys.toList.sorted)
