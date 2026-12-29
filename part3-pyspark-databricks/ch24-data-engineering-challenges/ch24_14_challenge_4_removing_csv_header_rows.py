csv_lines = ["book_id,title,price"] + [f"{i},Book {i},{10 + i}.99" for i in range(1, 11)]

with open(f"{base_path}/books.csv", "w") as f:
    f.write("\n".join(csv_lines) + "\n")

print(csv_lines[:3])
