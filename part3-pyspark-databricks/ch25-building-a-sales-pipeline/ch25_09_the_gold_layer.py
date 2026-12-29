book_sales = orders.groupBy("genre", "title").agg(
    F.sum("quantity").alias("books_sold"), F.sum("line_total").alias("revenue"))

genre_rank = Window.partitionBy("genre").orderBy(F.desc("books_sold"), F.desc("revenue"), "title")

top_books = (book_sales
    .withColumn("rank", F.row_number().over(genre_rank))
    .where(F.col("rank") == 1)
    .drop("rank")
    .orderBy("genre"))

top_books.write.mode("overwrite").format(FORMAT).save(f"{gold}/top_books_by_genre")
top_books.show()
