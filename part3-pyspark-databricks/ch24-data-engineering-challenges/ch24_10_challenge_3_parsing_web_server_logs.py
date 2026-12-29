log_lines = [
    '203.0.113.10 - - [26/Sep/2026:10:15:02 +0000] "GET /books/spark-guide HTTP/1.1" 200 5320 "-" "Mozilla/5.0 (X11; Linux x86_64)"',
    '203.0.113.10 - - [26/Sep/2026:10:15:09 +0000] "GET /cart HTTP/1.1" 200 812 "/books/spark-guide" "Mozilla/5.0 (X11; Linux x86_64)"',
    '198.51.100.7 - - [26/Sep/2026:10:16:40 +0000] "GET /books/unknown-title HTTP/1.1" 404 210 "-" "Mozilla/5.0 (Macintosh)"',
    '198.51.100.7 - - [26/Sep/2026:10:17:03 +0000] "POST /checkout HTTP/1.1" 500 97 "/cart" "Mozilla/5.0 (Macintosh)"',
    '192.0.2.44 - - [26/Sep/2026:10:18:21 +0000] "GET /books/spark-guide HTTP/1.1" 200 5320 "-" "ExampleBot/2.1"',
    'malformed line without the expected fields',
    '192.0.2.44 - - [26/Sep/2026:10:19:55 +0000] "GET /search?q=scala HTTP/1.1" 200 1450 "-" "ExampleBot/2.1"',
]

with open(f"{base_path}/access.log", "w") as f:
    f.write("\n".join(log_lines) + "\n")

raw_logs = spark.read.text(f"{base_path}/access.log")
raw_logs.show(3, truncate=60)
