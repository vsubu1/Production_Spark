println(amounts.reduce(_ + _))
println(amounts.reduce((a, b) => if (a > b) a else b))
