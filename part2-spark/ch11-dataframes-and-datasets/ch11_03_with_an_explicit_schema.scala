import org.apache.spark.sql.Row
import org.apache.spark.sql.types._

val schema = StructType(Seq(
  StructField("city", StringType, nullable = false),
  StructField("population", IntegerType, nullable = true)
))

val rows = Seq(Row("Calgary", 1665000), Row("Toronto", 3025000), Row("Banff", null))

val populationDF = spark.createDataFrame(spark.sparkContext.parallelize(rows), schema)

populationDF.printSchema()
populationDF.show()
