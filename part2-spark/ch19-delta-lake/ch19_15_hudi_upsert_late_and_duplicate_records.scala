// One batch from a change feed: a new email for C2, a late (older) change
// for C1 that must not win, a duplicate of the C2 change, and a new customer C3
val changes = Seq(
  ("C2", "Arjun", "arjun.k@example.com", 3L),
  ("C1", "Priya", "old.priya@example.com", 0L),
  ("C2", "Arjun", "arjun.k@example.com", 3L),
  ("C3", "Chen",  "chen@example.com",   2L)
).toDF("customer_id", "name", "email", "updated_at")

changes.write.format("hudi").options(hudiOptions)
  .option("hoodie.datasource.write.operation", "upsert")
  .option("hoodie.combine.before.upsert", "true")
  .mode("append").save(hudiPath)

spark.read.format("hudi").load(hudiPath)
  .select("customer_id", "name", "email", "updated_at").orderBy("customer_id").show(false)
