// The table grows; we now want monthly partitions for new data, plus city
spark.sql("ALTER TABLE local.bookstore.orders REPLACE PARTITION FIELD days(order_time) WITH months(order_time)")
spark.sql("ALTER TABLE local.bookstore.orders ADD PARTITION FIELD city")

spark.sql("""
  INSERT INTO local.bookstore.orders VALUES
    (1005, 'Toronto', 40.0, TIMESTAMP '2026-10-03 08:30:00')
""")

// Old files keep the old layout; new files use the new one. Nothing was rewritten.
spark.sql("""
  SELECT spec_id, count(*) AS data_files, sum(record_count) AS rows
  FROM local.bookstore.orders.files
  GROUP BY spec_id ORDER BY spec_id
""").show()

spark.sql("SELECT count(*) AS orders FROM local.bookstore.orders").show()
