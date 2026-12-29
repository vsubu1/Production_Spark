import org.apache.spark.sql.DataFrame

def assertSameData(actual: DataFrame, expected: DataFrame): Unit = {
  assert(actual.columns.toSeq == expected.columns.toSeq,
    s"Columns differ: ${actual.columns.mkString(",")} vs ${expected.columns.mkString(",")}")

  val actualRows = actual.collect().map(_.toString).sorted.toSeq
  val expectedRows = expected.collect().map(_.toString).sorted.toSeq
  assert(actualRows == expectedRows, s"Rows differ:\n$actualRows\nvs\n$expectedRows")
}

val salesInput = Seq(
  (1001, "Calgary", 50.0), (1002, "Toronto", 70.0), (1003, "Calgary", 40.0)
).toDF("order_id", "city", "amount")

val expected = Seq(("Toronto", 70.0, 1L), ("Calgary", 90.0, 2L))
  .toDF("city", "total_sales", "orders")

assertSameData(OrderTransforms.salesByCity(salesInput), expected)
println("salesByCity matches the expected result")
