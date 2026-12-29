supplier.createOrReplaceTempView("supplier")
nation.createOrReplaceTempView("nation")
region.createOrReplaceTempView("region")

supplier_details = spark.sql("""
    SELECT s.s_suppkey, s.s_name, n.n_name AS nation, r.r_name AS region, s.s_acctbal
    FROM supplier s
    JOIN nation n ON s.s_nationkey = n.n_nationkey
    JOIN region r ON n.n_regionkey = r.r_regionkey
""")

supplier_details.orderBy("s_suppkey").show()
