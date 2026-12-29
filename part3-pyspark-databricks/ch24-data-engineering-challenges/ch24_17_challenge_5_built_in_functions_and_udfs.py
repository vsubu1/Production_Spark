contracts = spark.createDataFrame(
    [(1, "AB-CGY", "2025-01-15 00:00:00", "2026-01-14 18:30:00"),
     (2, "ON-TOR", "2025-03-01 09:00:00", "2025-09-30 17:00:00"),
     (3, "BC-VAN", "2024-11-20 00:00:00", "2026-11-19 00:00:00"),
     (4, "AB-EDM", "2026-02-01 12:00:00", "2026-03-03 08:15:00")],
    ["contract_id", "store_code", "start_time", "end_time"])

contracts.printSchema()
