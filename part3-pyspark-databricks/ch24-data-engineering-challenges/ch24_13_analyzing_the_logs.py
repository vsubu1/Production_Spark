parsed.groupBy("status").count().orderBy("status").show()

(parsed.where(F.col("method") == "GET")
    .groupBy("path").count()
    .orderBy(F.desc("count"), "path")
    .show(3, truncate=False))
