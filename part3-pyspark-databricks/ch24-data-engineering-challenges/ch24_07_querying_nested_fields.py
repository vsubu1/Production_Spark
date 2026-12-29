web_orders.createOrReplaceTempView("web_orders")

spark.sql("""
    SELECT order_id,
           customer.name AS customer_name,
           customer.city AS city,
           size(items)   AS item_count,
           items[0].title AS first_title
    FROM web_orders
    ORDER BY order_id
""").show()
