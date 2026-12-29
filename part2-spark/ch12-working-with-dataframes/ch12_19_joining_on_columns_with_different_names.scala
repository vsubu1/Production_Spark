val provinces = Seq(("Calgary", "AB"), ("Toronto", "ON"), ("Vancouver", "BC"))
  .toDF("city_name", "province")

orders.join(provinces, orders("city") === provinces("city_name"), "inner")
  .select("order_id", "city", "province")
  .orderBy("order_id")
  .show(4)
