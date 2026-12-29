def check(description, condition):
    status = "PASS" if condition else "FAIL"
    print(f"[{status}] {description}")
    return condition

results = [
    check("Silver orders are not empty", orders.count() > 0),
    check("Order IDs are unique", orders.count() == orders.select("order_id").distinct().count()),
    check("Every order has a customer name", orders.where(F.col("name").isNull()).count() == 0),
    check("Every order has a book title", orders.where(F.col("title").isNull()).count() == 0),
    check("Gold revenue matches silver revenue",
          daily_city_sales.agg(F.sum("revenue")).first()[0]
          == orders.agg(F.sum("line_total")).first()[0]),
    check("Quarantined records are below 30%",
          quarantine.count() / bronze_orders.count() < 0.30),
]

if not all(results):
    raise Exception("Data quality checks failed")
print("All data quality checks passed")
