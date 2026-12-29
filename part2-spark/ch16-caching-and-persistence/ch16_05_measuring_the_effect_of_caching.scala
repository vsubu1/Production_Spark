import org.apache.spark.sql.functions._

val data = spark.range(1, 1000000)
  .selectExpr("id % 1000 AS bucket", "sha2(cast(id AS string), 512) AS hash")

def time[T](label: String)(block: => T): T = {
  val start = System.nanoTime()
  val result = block
  println(f"$label: ${(System.nanoTime() - start) / 1e9}%.2f seconds")
  result
}

def runQuery(): Unit =
  data.groupBy("bucket").agg(max("hash")).write.format("noop").mode("overwrite").save()

time("Without cache, run 1")(runQuery())
time("Without cache, run 2")(runQuery())

data.cache()
time("With cache, run 1 (fills the cache)")(runQuery())
time("With cache, run 2")(runQuery())

data.unpersist()
