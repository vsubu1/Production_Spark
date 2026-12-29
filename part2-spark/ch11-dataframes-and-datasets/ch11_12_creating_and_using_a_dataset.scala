val torontoAmounts = orderDS
  .filter(order => order.city == "Toronto")
  .map(order => order.amount * 1.13)

torontoAmounts.show()
