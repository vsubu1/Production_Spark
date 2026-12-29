val members = Seq(("Priya", "2026-01-15"), ("Arjun", "2025-12-01")).toDF("name", "joined")
members.select($"name",
  datediff(to_date(lit("2026-09-26")), to_date($"joined")).as("days_member")).show()
