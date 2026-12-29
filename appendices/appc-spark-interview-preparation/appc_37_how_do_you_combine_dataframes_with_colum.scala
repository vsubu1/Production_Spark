val a = Seq((1, "Calgary")).toDF("id", "city")
val b = Seq(("Toronto", 2)).toDF("city", "id")
a.unionByName(b).show()
