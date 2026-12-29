val usesBroadcast = spark.sql("""
  SELECT /*+ BROADCAST(d) */ e.name, d.dept_name
  FROM employees e JOIN departments d ON e.dept_id = d.dept_id
""").queryExecution.executedPlan.toString.contains("BroadcastHashJoin")

println(s"Broadcast join used: $usesBroadcast")
