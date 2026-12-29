def largest[T: Ordering](items: List[T]): T = items.max

println(largest(List(35.0, 50.0, 15.0)))
println(largest(List("Maple Tales", "Spark Guide", "Scala Basics")))
