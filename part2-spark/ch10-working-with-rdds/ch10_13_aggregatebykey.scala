val totalsAndCounts = cityAmounts.aggregateByKey((0.0, 0))(
  (acc, amount) => (acc._1 + amount, acc._2 + 1),
  (a, b) => (a._1 + b._1, a._2 + b._2)
)

val averageByCity = totalsAndCounts.mapValues { case (total, count) => total / count }

averageByCity.collect().sorted.foreach(println)
