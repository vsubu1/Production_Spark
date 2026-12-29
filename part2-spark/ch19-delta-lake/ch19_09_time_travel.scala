// The table exactly as it was first created
val firstVersion = spark.read.format("delta").option("versionAsOf", 0).load(path)

// The table as it was at a given time, here the time of the first commit
val firstCommitTime = DeltaTable.forPath(spark, path).history()
  .where("version = 0").select("timestamp").head().getTimestamp(0)

val atFirstCommit = spark.read.format("delta")
  .option("timestampAsOf", firstCommitTime.toString)
  .load(path)

println(s"Version 0: ${firstVersion.count()} rows, at the first commit: ${atFirstCommit.count()} rows")
