def reminder(name: String, days: Int = 7, channel: String = "email"): String =
  s"Remind $name in $days days by $channel"

println(reminder("Priya"))
println(reminder(channel = "SMS", name = "Arjun"))
