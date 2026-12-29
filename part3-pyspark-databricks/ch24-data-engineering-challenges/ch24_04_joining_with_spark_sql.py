supplier_details.createOrReplaceTempView("supplier_details")

spark.sql("""
    SELECT region, COUNT(*) AS suppliers, ROUND(AVG(s_acctbal), 2) AS avg_balance
    FROM supplier_details
    GROUP BY region
    ORDER BY region
""").show()
