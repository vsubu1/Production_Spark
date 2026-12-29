orders_csv = """order_id,order_ts,customer_id,book_id,quantity,unit_price
1001,2026-09-24 09:15:00,C1,B1,1,50.00
1002,2026-09-24 11:40:00,C2,B2,2,35.00
1003,2026-09-24 14:05:00,C3,B1,1,50.00
1004,2026-09-24 16:30:00,C4,B4,3,18.00
1002,2026-09-24 11:40:00,C2,B2,2,35.00
1005,2026-09-25 08:50:00,C1,B3,1,40.00
1006,2026-09-25 10:10:00,C5,B5,2,22.00
1007,2026-09-25 13:25:00,C2,B1,1,abc
1008,2026-09-25 15:45:00,C3,B6,1,45.00
1009,2026-09-25 17:00:00,,B2,1,35.00
1010,2026-09-26 09:30:00,C4,B1,2,50.00
1011,2026-09-26 12:00:00,C6,B3,1,40.00
1012,2026-09-26 14:20:00,C1,B6,-1,45.00
1006,2026-09-25 10:12:00,C5,B5,3,22.00
"""

customers_json = "\n".join([
    '{"customer_id": "C1", "name": "Priya", "city": "Calgary", "tier": "Gold"}',
    '{"customer_id": "C2", "name": "Arjun", "city": "Toronto", "tier": "Silver"}',
    '{"customer_id": "C3", "name": "Maria", "city": "Vancouver", "tier": "Gold"}',
    '{"customer_id": "C4", "name": "Chen", "city": "Toronto", "tier": "Bronze"}',
    '{"customer_id": "C5", "name": "Omar", "city": "Calgary", "tier": "Silver"}',
    '{"customer_id": "C6", "name": "Lena", "city": "Edmonton", "tier": "Bronze"}',
]) + "\n"

books_csv = """book_id,title,genre
B1,Spark Guide,Technology
B2,Scala Basics,Technology
B3,Maple Tales,Fiction
B4,Rocky Trails,Travel
B5,Prairie Nights,Fiction
B6,Data at Scale,Technology
"""

files = {"orders.csv": orders_csv, "customers.json": customers_json, "books.csv": books_csv}
for name, content in files.items():
    with open(f"{landing}/{name}", "w") as f:
        f.write(content)

print(sorted(os.listdir(landing)))
