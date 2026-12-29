from pyspark.sql import functions as F

region = spark.createDataFrame(
    [(0, "AFRICA"), (1, "AMERICA"), (2, "ASIA"), (3, "EUROPE")],
    "r_regionkey INT, r_name STRING")

nation = spark.createDataFrame(
    [(0, "ALGERIA", 0), (1, "ARGENTINA", 1), (2, "BRAZIL", 1), (3, "CANADA", 1),
     (8, "INDIA", 2), (12, "JAPAN", 2), (6, "FRANCE", 3), (7, "GERMANY", 3)],
    "n_nationkey INT, n_name STRING, n_regionkey INT")

supplier = spark.createDataFrame(
    [(1, "Supplier#001", 3, 5755.94), (2, "Supplier#002", 3, 4032.68),
     (3, "Supplier#003", 7, 4192.40), (4, "Supplier#004", 8, 4641.08),
     (5, "Supplier#005", 12, -283.84), (6, "Supplier#006", 0, 1365.79),
     (7, "Supplier#007", 2, 6820.35), (8, "Supplier#008", 6, 7627.85)],
    "s_suppkey INT, s_name STRING, s_nationkey INT, s_acctbal DOUBLE")

print(supplier.count(), nation.count(), region.count())
