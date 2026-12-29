val expensive = sc.parallelize(1 to 1000).map(n => n * 2)
expensive.cache()

println(expensive.count())
println(expensive.max())
expensive.unpersist()
