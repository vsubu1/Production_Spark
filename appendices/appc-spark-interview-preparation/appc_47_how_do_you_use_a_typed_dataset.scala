val orderDS = orders.as[OrderRow]
println(orderDS.filter(o => o.qty > 1).map(o => o.title).collect().sorted.mkString(", "))
