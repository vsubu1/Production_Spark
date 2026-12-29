DeltaTable.forPath(spark, path).history()
  .select("version", "timestamp", "operation")
  .orderBy("version")
  .show(false)
