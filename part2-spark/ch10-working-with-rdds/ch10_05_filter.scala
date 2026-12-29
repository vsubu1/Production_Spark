val calgaryOrders = orderLines.filter(line => line.contains(",Calgary,"))

calgaryOrders.collect().foreach(println)
