spark.sql("""
  CREATE OR REPLACE TEMP VIEW order_changes AS SELECT * FROM VALUES
    (1002, 'Toronto', 75.0, TIMESTAMP '2026-09-26 11:15:00'),
    (1004, 'Calgary', 30.0, TIMESTAMP '2026-09-27 12:05:00')
  AS t(order_id, city, amount, order_time)
""")

spark.sql("""
  MERGE INTO local.bookstore.orders t
  USING order_changes s
  ON t.order_id = s.order_id
  WHEN MATCHED THEN UPDATE SET *
  WHEN NOT MATCHED THEN INSERT *
""")

spark.sql("SELECT order_id, city, amount FROM local.bookstore.orders ORDER BY order_id").show()
