val bigCities = spark.sql("SELECT city, SUM(amount) AS total FROM orders GROUP BY city")
  .where($"total" > 100)

bigCities.show()
