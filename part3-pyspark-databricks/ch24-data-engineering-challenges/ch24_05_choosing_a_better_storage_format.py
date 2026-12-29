(supplier_details
    .write.mode("overwrite")
    .partitionBy("region")
    .parquet(f"{base_path}/supplier_details"))

asia = spark.read.parquet(f"{base_path}/supplier_details").where(F.col("region") == "ASIA")
asia.select("s_name", "nation", "s_acctbal").orderBy("s_name").show()
