import json

orders_json = [
    {"order_id": 5001, "order_date": "2026-08-14",
     "customer": {"id": "C1", "name": "Priya", "city": "Calgary"},
     "items": [{"title": "Spark Guide", "genre": "Technology", "qty": 1, "price": 50.0},
               {"title": "Maple Tales", "genre": "Fiction", "qty": 2, "price": 15.0}]},
    {"order_id": 5002, "order_date": "2026-08-20",
     "customer": {"id": "C2", "name": "Arjun", "city": "Toronto"},
     "items": [{"title": "Prairie Nights", "genre": "Fiction", "qty": 1, "price": 22.0}]},
    {"order_id": 5003, "order_date": "2026-09-03",
     "customer": {"id": "C3", "name": "Maria", "city": "Vancouver"},
     "items": [{"title": "Scala Basics", "genre": "Technology", "qty": 1, "price": 35.0},
               {"title": "Data at Scale", "genre": "Technology", "qty": 1, "price": 45.0}]},
    {"order_id": 5004, "order_date": "2026-09-11",
     "customer": {"id": "C1", "name": "Priya", "city": "Calgary"},
     "items": [{"title": "Rocky Trails", "genre": "Travel", "qty": 3, "price": 18.0}]}
]

with open(f"{base_path}/web_orders.json", "w") as f:
    for record in orders_json:
        f.write(json.dumps(record) + "\n")

web_orders = spark.read.json(f"{base_path}/web_orders.json")
web_orders.printSchema()
