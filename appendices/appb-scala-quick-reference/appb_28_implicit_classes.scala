implicit class PriceOps(val price: Double) {
  def withGst: Double = price * 1.05
}

println(40.0.withGst)
