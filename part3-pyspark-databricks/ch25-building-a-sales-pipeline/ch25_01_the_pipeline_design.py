import os
from pyspark.sql import functions as F
from pyspark.sql.window import Window

# On Databricks: base_path = "/Volumes/workspace/default/lab_files" and FORMAT = "delta"
base_path = "/tmp/bookstore/pipeline"
FORMAT = "parquet"

landing = f"{base_path}/landing"
bronze = f"{base_path}/bronze"
silver = f"{base_path}/silver"
gold = f"{base_path}/gold"
os.makedirs(landing, exist_ok=True)

spark.conf.set("spark.sql.session.timeZone", "UTC")
print(FORMAT, landing)
