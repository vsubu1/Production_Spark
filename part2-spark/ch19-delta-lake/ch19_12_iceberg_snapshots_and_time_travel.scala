spark.sql("""
  SELECT snapshot_id, operation, summary['added-records'] AS added
  FROM local.bookstore.orders.snapshots
  ORDER BY committed_at
""").show(false)

val firstSnapshot = spark.sql(
  "SELECT snapshot_id FROM local.bookstore.orders.snapshots ORDER BY committed_at LIMIT 1"
).first().getLong(0)

spark.sql(s"""
  SELECT order_id, city, amount FROM local.bookstore.orders
  VERSION AS OF $firstSnapshot ORDER BY order_id
""").show()
