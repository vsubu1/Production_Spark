val (total, count) = amounts.aggregate((0.0, 0))(
  (acc, amount) => (acc._1 + amount, acc._2 + 1),
  (a, b) => (a._1 + b._1, a._2 + b._2)
)

println(f"Average order amount: ${total / count}%.2f")
