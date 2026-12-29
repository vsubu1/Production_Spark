// A downstream job remembers when it last read the table, in Hudi's time format
val lastProcessed = java.time.LocalDateTime.now()
  .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"))

// The next run of the feed brings one new customer
Seq(("C4", "Meera", "meera@example.com", 4L)).toDF("customer_id", "name", "email", "updated_at")
  .write.format("hudi").options(hudiOptions)
  .option("hoodie.datasource.write.operation", "upsert")
  .mode("append").save(hudiPath)

// The downstream job reads only the rows committed after that time
spark.read.format("hudi")
  .option("hoodie.datasource.query.type", "incremental")
  .option("hoodie.datasource.read.begin.instanttime", lastProcessed)
  .load(hudiPath)
  .select("customer_id", "name", "email").orderBy("customer_id").show(false)
