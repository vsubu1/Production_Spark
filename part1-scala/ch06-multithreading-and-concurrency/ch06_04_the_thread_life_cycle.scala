val thread = new Thread(() => Thread.sleep(200))

println(thread.getState)
thread.start()
Thread.sleep(50)
println(thread.getState)
thread.join()
println(thread.getState)
