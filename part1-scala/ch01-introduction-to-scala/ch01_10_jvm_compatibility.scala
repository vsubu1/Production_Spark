import java.time.LocalDate

val orderDate = LocalDate.of(2026, 9, 26)
println(s"Delivery date: ${orderDate.plusDays(5)}")
