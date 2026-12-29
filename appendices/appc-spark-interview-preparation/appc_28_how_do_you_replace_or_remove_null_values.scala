val withNulls = Seq((1, "Calgary", Some(50.0)), (2, null, None)).toDF("id", "city", "amount")

withNulls.na.fill(Map("city" -> "Unknown", "amount" -> 0.0)).show()
println(withNulls.na.drop().count())
