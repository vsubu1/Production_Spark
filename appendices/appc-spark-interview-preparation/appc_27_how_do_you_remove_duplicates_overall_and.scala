val repeated = orders.union(orders.where($"order_id" === 1001))
println(repeated.count())
println(repeated.dropDuplicates().count())
println(repeated.dropDuplicates("customer_id").count())
