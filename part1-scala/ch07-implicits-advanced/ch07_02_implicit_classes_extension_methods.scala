implicit class TitleFormatter(s: String) {
  def toTitleCase: String = s.split(" ").map(_.capitalize).mkString(" ")
}

println("spark guide".toTitleCase)
println("learning scala the easy way".toTitleCase)
