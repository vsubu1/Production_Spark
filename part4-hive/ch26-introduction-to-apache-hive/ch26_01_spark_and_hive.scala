println(spark.conf.get("spark.sql.catalogImplementation"))

spark.sql("CREATE DATABASE IF NOT EXISTS bookstore_hr")
spark.sql("SHOW DATABASES").where($"namespace" === "bookstore_hr").show()
