val statusCode = "S"

val message = statusCode match {
  case "P" => "Your order has been placed"
  case "S" => "Your order has been shipped"
  case "D" => "Your order has been delivered"
  case _   => "Unknown status"
}

println(message)
