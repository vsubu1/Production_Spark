orders.select(
  $"order_id",
  to_date($"order_date").as("order_date"),
  datediff(lit("2026-09-30"), to_date($"order_date")).as("days_ago"),
  date_format(to_date($"order_date"), "EEEE").as("weekday")
).show(3)
