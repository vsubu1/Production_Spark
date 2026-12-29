val marks = sc.parallelize(Seq(80, 90, 70), 3)

println(marks.fold(0)(_ + _))
println(marks.fold(5)(_ + _))
