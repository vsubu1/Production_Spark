// Start the shell with the Iceberg options from Section 19.9
spark.sql("""
  CREATE TABLE local.bookstore.orders (
    order_id INT, city STRING, amount DOUBLE, order_time TIMESTAMP)
  USING iceberg
  PARTITIONED BY (days(order_time))
""")

spark.sql("""
  INSERT INTO local.bookstore.orders VALUES
    (1001, 'Calgary',   50.0, TIMESTAMP '2026-09-26 10:02:00'),
    (1002, 'Toronto',   70.0, TIMESTAMP '2026-09-26 11:15:00'),
    (1003, 'Vancouver', 50.0, TIMESTAMP '2026-09-27 09:40:00')
""")

// The filter is on order_time; Iceberg uses the hidden day partition by itself
spark.sql("""
  SELECT order_id, city, amount FROM local.bookstore.orders
  WHERE order_time >= TIMESTAMP '2026-09-27 00:00:00'
""").show()

spark.sql("SELECT partition, record_count FROM local.bookstore.orders.partitions ORDER BY partition").show(false)
