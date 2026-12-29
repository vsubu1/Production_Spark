import org.apache.spark.util.SizeEstimator

val asObjects = (1 to 100000).map(i => (i, s"order-$i")).toList
val asArray = (1 to 100000).toArray

println(f"List of tuples: ${SizeEstimator.estimate(asObjects) / 1024.0 / 1024}%.1f MB")
println(f"Array of Int:   ${SizeEstimator.estimate(asArray) / 1024.0 / 1024}%.1f MB")
