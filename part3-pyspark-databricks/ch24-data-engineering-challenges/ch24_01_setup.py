import os

# On Databricks, use: base_path = "/Volumes/workspace/default/lab_files"
base_path = "/tmp/bookstore/lab"
os.makedirs(base_path, exist_ok=True)
spark.conf.set("spark.sql.session.timeZone", "UTC")
