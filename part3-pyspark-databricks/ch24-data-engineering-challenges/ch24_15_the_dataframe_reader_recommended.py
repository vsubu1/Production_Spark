books = (spark.read
         .option("header", "true")
         .schema("book_id INT, title STRING, price DOUBLE")
         .csv(f"{base_path}/books.csv"))

print(books.count())
books.show(3)
