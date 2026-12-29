val df = spark.range(1, 1000001).selectExpr(
  "id",
  "id % 100 AS bucket",
  "CASE WHEN id % 3 = 0 THEN 'Calgary' WHEN id % 3 = 1 THEN 'Toronto' ELSE 'Vancouver' END AS city",
  "cast(id * 1.5 AS double) AS amount")

df.write.mode("overwrite").option("header", "true").csv("/tmp/bookstore/formats/cmp_csv")
df.write.mode("overwrite").json("/tmp/bookstore/formats/cmp_json")
df.write.mode("overwrite").parquet("/tmp/bookstore/formats/cmp_parquet")
df.write.mode("overwrite").orc("/tmp/bookstore/formats/cmp_orc")

import java.io.File
def sizeMB(path: String): Double =
  new File(path).listFiles.filter(_.isFile).map(_.length).sum / 1024.0 / 1024

Seq("csv", "json", "parquet", "orc").foreach { fmt =>
  println(f"$fmt%-8s ${sizeMB(s"/tmp/bookstore/formats/cmp_$fmt")}%6.1f MB")
}
