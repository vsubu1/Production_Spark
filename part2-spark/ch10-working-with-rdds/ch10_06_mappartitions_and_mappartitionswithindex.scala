val tagged = orderLines.mapPartitionsWithIndex { (index, lines) =>
  lines.map(line => s"partition $index -> order ${line.split(",")(0)}")
}

tagged.collect().foreach(println)
