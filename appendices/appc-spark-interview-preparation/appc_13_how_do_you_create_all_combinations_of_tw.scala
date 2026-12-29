val formats = sc.parallelize(List("Paperback", "eBook"))
val regions = sc.parallelize(List("West", "East"))
println(formats.cartesian(regions).collect().sorted.mkString(", "))
