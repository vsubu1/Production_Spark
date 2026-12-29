employees.select(
    "name",
    F.lower("name").alias("name_lower"),
    F.length("name").alias("name_length"),
    F.substring_index("email", "@", 1).alias("email_user")
).show()
