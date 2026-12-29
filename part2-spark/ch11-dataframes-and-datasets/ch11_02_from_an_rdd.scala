val cityRDD = sc.parallelize(Seq(("Calgary", "AB"), ("Toronto", "ON")))
val cityDF = cityRDD.toDF("city", "province")

cityDF.show()
