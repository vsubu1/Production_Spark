// Start the shell with the Hudi options from Section 19.10
import spark.implicits._

val hudiPath = "/tmp/bookstore/hudi/customers"
val hudiOptions = Map(
  "hoodie.table.name" -> "customers",
  "hoodie.datasource.write.recordkey.field" -> "customer_id",
  "hoodie.datasource.write.precombine.field" -> "updated_at",
  "hoodie.datasource.write.partitionpath.field" -> "",
  "hoodie.datasource.write.table.type" -> "COPY_ON_WRITE"
)

val customers = Seq(
  ("C1", "Priya", "priya@example.com", 1L),
  ("C2", "Arjun", "arjun@example.com", 1L)
).toDF("customer_id", "name", "email", "updated_at")

customers.write.format("hudi").options(hudiOptions).mode("overwrite").save(hudiPath)

spark.read.format("hudi").load(hudiPath)
  .select("customer_id", "name", "email", "updated_at").orderBy("customer_id").show(false)
