import org.apache.spark.sql.types._

val result = OrderTransforms.addTax(Seq((1001, 19.99)).toDF("order_id", "amount"))

val expectedSchema = StructType(Seq(
  StructField("order_id", IntegerType, nullable = false),
  StructField("amount", DoubleType, nullable = false),
  StructField("amount_with_tax", DoubleType, nullable = true)
))

println(result.schema == expectedSchema)
result.printSchema()
