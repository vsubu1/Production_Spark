val onePerCustomerBook = orders.dropDuplicates("customer_id", "book")

println(onePerCustomerBook.count())
