val quantities = List(1, 2, 3, 4)

println(quantities.patch(2, Seq(5), 1))
println(quantities.patch(2, Seq(5), 2))
println(quantities.patch(2, Seq(5), 0))
