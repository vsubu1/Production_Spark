val customers = Seq(
  ("C1", "Priya", "priya@example.com"),
  ("C2", "Arjun", "arjun@example.com")
).toDF("customer_id", "name", "email")

val customersPath = "/tmp/bookstore/delta/customers"
customers.write.format("delta").mode("overwrite").save(customersPath)

// Today's changes: Arjun changed his email, and Chen is a new customer
val changes = Seq(
  ("C2", "Arjun", "arjun.k@example.com"),
  ("C4", "Chen",  "chen@example.com")
).toDF("customer_id", "name", "email")

DeltaTable.forPath(spark, customersPath).as("target")
  .merge(changes.as("source"), "target.customer_id = source.customer_id")
  .whenMatched().updateAll()
  .whenNotMatched().insertAll()
  .execute()

spark.read.format("delta").load(customersPath).orderBy("customer_id").show(false)
