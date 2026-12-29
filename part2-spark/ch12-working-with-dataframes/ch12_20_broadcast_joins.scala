val joined = orders.join(broadcast(provinces), orders("city") === provinces("city_name"))

println(joined.count())
