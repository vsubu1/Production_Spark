lines = spark.sparkContext.textFile(f"{base_path}/books.csv", 3)

# Approach 1: filter by content (simple, but not generic)
no_header_1 = lines.filter(lambda line: not line.startswith("book_id"))

# Approach 2: compare with the first line (generic)
header = lines.first()
no_header_2 = lines.filter(lambda line: line != header)

# Approach 3: drop the first line of the first partition (most efficient)
def drop_header(index, rows):
    if index == 0:
        next(rows, None)
    return rows

no_header_3 = lines.mapPartitionsWithIndex(drop_header)

print(no_header_1.count(), no_header_2.count(), no_header_3.count())
