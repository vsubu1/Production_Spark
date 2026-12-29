val salesByCity = ordersStream.groupBy("city").agg(sum("amount").as("total_sales"))
