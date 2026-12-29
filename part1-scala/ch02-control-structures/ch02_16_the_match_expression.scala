val amount = 250.0

val priority = amount match {
  case a if a >= 200 => "High"
  case a if a >= 100 => "Medium"
  case _             => "Normal"
}

println(s"Priority: $priority")
