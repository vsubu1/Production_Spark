spark.sql("""
  SELECT region, rep, amount
  FROM (
    SELECT region, rep, amount,
           DENSE_RANK() OVER (PARTITION BY region ORDER BY amount DESC) AS sales_rank
    FROM sales
  ) ranked
  WHERE sales_rank = 2
  ORDER BY region
""").show()
