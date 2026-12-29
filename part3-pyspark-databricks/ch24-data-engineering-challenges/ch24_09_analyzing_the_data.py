from pyspark.sql.window import Window

by_month_genre = (order_lines
    .groupBy(F.date_format("order_date", "yyyy-MM").alias("month"), "genre")
    .agg(F.sum("qty").alias("books_sold"), F.sum("line_total").alias("revenue")))

top_rank = Window.partitionBy("month").orderBy(F.desc("books_sold"), F.desc("revenue"))

(by_month_genre
    .withColumn("rank", F.row_number().over(top_rank))
    .where("rank = 1")
    .drop("rank")
    .orderBy("month")
    .show())
