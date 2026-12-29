val numbersDF = spark.range(1, 15).toDF("number")

println(numbersDF.rdd.getNumPartitions)
