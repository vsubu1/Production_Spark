builtin = (contracts
    .withColumn("province", F.split("store_code", "-").getItem(0))
    .withColumn("city", F.split("store_code", "-").getItem(1))
    .withColumn("days", F.datediff(F.to_date("end_time"), F.to_date("start_time")))
    .drop("store_code"))

builtin.select("contract_id", "province", "city", "days").show()
