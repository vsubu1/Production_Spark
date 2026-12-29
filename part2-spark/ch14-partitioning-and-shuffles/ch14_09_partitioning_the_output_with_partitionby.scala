orders.write.mode("overwrite").partitionBy("city").parquet("/tmp/bookstore/orders_by_city")

import java.io.File
new File("/tmp/bookstore/orders_by_city").list().filter(_.startsWith("city=")).sorted.foreach(println)
