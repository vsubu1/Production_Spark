val bigDF = spark.range(1, 50000000).selectExpr("id", "id % 100 as bucket")

// First run: Spark computes bigDF from scratch
bigDF.groupBy("bucket").count().count()

// Cache it, and run the same query twice
bigDF.cache()
bigDF.groupBy("bucket").count().count()   // fills the cache
bigDF.groupBy("bucket").count().count()   // reads from the cache
