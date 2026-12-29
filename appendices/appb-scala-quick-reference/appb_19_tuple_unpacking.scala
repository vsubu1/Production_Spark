val (title, copies) = ("Maple Tales", 4)
println(s"$title: $copies")

List(("Calgary", 90.0), ("Toronto", 220.0)).foreach { case (city, sales) =>
  println(s"$city -> $sales")
}
