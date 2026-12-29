val logLine = "10:01 ERROR payment failed; 10:02 INFO retry; 10:03 ERROR timeout"
val pattern = "ERROR"

val exists = logLine.contains(pattern)
val firstIndex = logLine.indexOf(pattern)
val lastIndex = logLine.lastIndexOf(pattern)
val totalCount = pattern.r.findAllMatchIn(logLine).length
val allPositions = pattern.r.findAllMatchIn(logLine).map(_.start).toList

println(s"Pattern exists: $exists")
println(s"First occurrence at index: $firstIndex")
println(s"Last occurrence at index: $lastIndex")
println(s"Total occurrences: $totalCount")
println(s"All positions: $allPositions")
