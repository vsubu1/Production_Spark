object StoreConfig {
  val storeName = "Maple Books"
  val taxRate = 0.05

  def formatPrice(amount: Double): String = f"$$$amount%.2f"
}

println(StoreConfig.storeName)
println(StoreConfig.formatPrice(45.5))
