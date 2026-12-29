val september = Seq((1001, "Calgary")).toDF("order_id", "city")
val october   = Seq(("Toronto", 1101)).toDF("city", "order_id")

september.unionByName(october).show()
