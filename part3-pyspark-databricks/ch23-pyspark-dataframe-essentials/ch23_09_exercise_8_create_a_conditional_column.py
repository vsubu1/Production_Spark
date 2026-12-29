banded = employees.withColumn(
    "pay_band",
    F.when(F.col("salary") >= 65000, "Senior")
     .when(F.col("salary").isNotNull(), "Standard")
     .otherwise("Unknown"))

banded.select("name", "salary", "pay_band").show()
