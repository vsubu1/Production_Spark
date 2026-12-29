parsed = logs.where(F.col("status").isNotNull())
failed = logs.where(F.col("status").isNull())

print(f"Parsed lines: {parsed.count()}, failed lines: {failed.count()}")
failed.select("raw").show(truncate=False)
