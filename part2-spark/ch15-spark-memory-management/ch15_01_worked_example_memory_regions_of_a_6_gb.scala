val heapMB = 6144.0
val reservedMB = 300.0
val memoryFraction = 0.6
val storageFraction = 0.5

val usable = heapMB - reservedMB
val sparkMemory = usable * memoryFraction
val storage = sparkMemory * storageFraction
val execution = sparkMemory - storage
val userMemory = usable * (1 - memoryFraction)
val overhead = math.max(heapMB * 0.10, 384)

def show(name: String, mb: Double): Unit =
  println(f"$name%-18s ${mb}%8.0f MB  ${mb / heapMB * 100}%5.1f%% of heap")

show("Reserved", reservedMB)
show("User memory", userMemory)
show("Spark memory", sparkMemory)
show("  Storage", storage)
show("  Execution", execution)
println(f"Memory overhead    $overhead%8.0f MB  (outside the heap)")
