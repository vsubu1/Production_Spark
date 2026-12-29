spark.sparkContext.setCheckpointDir("/tmp/bookstore/checkpoints")

val checkpointed = ordersDF.checkpoint()   // writes the data and returns a new DataFrame

println(checkpointed.count())
