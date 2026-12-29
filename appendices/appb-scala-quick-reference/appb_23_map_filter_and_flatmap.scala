val orderLines = List("Spark Guide;Maple Tales", "Scala Basics")

println(orderLines.map(_.length))
println(orderLines.filter(_.contains(";")))
println(orderLines.flatMap(_.split(";")))
