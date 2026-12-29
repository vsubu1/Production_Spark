import org.apache.spark.sql.functions._
import org.apache.spark.sql.types._
import org.apache.hadoop.fs.Path

val streamBase = new Path("/tmp/bookstore/stream")
streamBase.getFileSystem(spark.sparkContext.hadoopConfiguration).delete(streamBase, true)

val inputDir = "/tmp/bookstore/stream/orders_in"

Seq(
  (1001, "Calgary", 50.0, "2026-09-26 10:00:05"),
  (1002, "Toronto", 70.0, "2026-09-26 10:01:10")
).toDF("order_id", "city", "amount", "order_time")
  .write.mode("overwrite").json(inputDir + "/batch1")

Seq(
  (1003, "Calgary", 40.0, "2026-09-26 10:03:20"),
  (1004, "Toronto", 150.0, "2026-09-26 10:06:45")
).toDF("order_id", "city", "amount", "order_time")
  .write.mode("overwrite").json(inputDir + "/batch2")
