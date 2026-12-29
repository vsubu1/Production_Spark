val amountsByCity = cityAmounts.groupByKey()

amountsByCity.mapValues(_.toList.sorted).collect().sortBy(_._1).foreach(println)
