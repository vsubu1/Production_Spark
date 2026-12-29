val amounts = sc.parallelize(List(50.0, 70.0, 40.0, 150.0), 2)

val (total, count) = amounts.aggregate((0.0, 0))(
  (acc, x) => (acc._1 + x, acc._2 + 1),
  (a, b) => (a._1 + b._1, a._2 + b._2))

println(s"Average: ${total / count}")
