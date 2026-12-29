val salesByCity = cityAmounts.reduceByKey(_ + _)

salesByCity.collect().sorted.foreach(println)
