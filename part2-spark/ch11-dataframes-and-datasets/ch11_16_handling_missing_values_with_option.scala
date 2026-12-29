val customers = Seq(
  Customer(1, "Priya", Some("403-555-0101")),
  Customer(2, "Arjun", None)
).toDS()

customers.show()

customers.collect().foreach { c =>
  val phone = c.phone match {
    case Some(number) => number
    case None         => "not provided"
  }
  println(s"${c.name}: $phone")
}
