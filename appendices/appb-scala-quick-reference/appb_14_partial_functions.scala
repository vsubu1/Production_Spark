val pricePerCopy: PartialFunction[(Double, Int), Double] = {
  case (total, copies) if copies > 0 => total / copies
}

println(pricePerCopy.isDefinedAt((50.0, 0)))
println(List((100.0, 4), (30.0, 0)).collect(pricePerCopy))
