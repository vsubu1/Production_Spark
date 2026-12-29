trait Discountable { def discounted(price: Double): Double = price * 0.9 }
trait Taxable { def withTax(price: Double): Double = price * 1.05 }

class OnlineOrder extends Discountable with Taxable

val order = new OnlineOrder
println(order.withTax(order.discounted(100.0)))
