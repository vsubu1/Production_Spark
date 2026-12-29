val cities = List("Calgary", "Toronto")
val formats = List("Paperback", "eBook")

val combinations = for {
  city   <- cities
  format <- formats
  if !(city == "Toronto" && format == "eBook")
} yield s"$city-$format"

println(combinations)
