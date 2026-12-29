val salesDF = Seq(
  ("West", "Amy",  400),
  ("West", "Ben",  250),
  ("West", "Cara", 250),
  ("East", "Dan",  500),
  ("East", "Elle", 500),
  ("East", "Finn", 300)
).toDF("region", "rep", "amount")

salesDF.createOrReplaceTempView("sales")
