orders.groupBy("city").agg(countDistinct("customer_id").as("customers")).orderBy("city").show()
