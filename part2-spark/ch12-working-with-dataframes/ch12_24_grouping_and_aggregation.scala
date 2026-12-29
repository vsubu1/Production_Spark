val cleanOrders = orders.dropDuplicates().na.drop(Seq("city"))

cleanOrders.groupBy("city").count().orderBy("city").show()
cleanOrders.groupBy("city").sum("amount").orderBy("city").show()
