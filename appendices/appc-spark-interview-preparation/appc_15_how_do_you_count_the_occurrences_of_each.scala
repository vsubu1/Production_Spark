val formats = sc.parallelize(List("eBook", "Paperback", "eBook", "eBook"))
println(formats.countByValue().toSeq.sorted.mkString(", "))
