val running = Window.orderBy("order_id").rowsBetween(Window.unboundedPreceding, Window.currentRow)

orders.select($"order_id", $"amount", sum("amount").over(running).as("running_total")).show()
