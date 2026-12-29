val quantities = List(1, 2, 3, 2)

val replaced = quantities.map {
  case 2 => 5
  case other => other
}

println(replaced)
