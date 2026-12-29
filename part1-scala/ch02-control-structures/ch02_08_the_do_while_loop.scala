var attempt = 1

do {
  println(s"Connecting to the database, attempt $attempt")
  attempt += 1
} while (attempt <= 3)
