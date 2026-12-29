skills = employees.select("name", F.explode("skills").alias("skill"))
skills.orderBy("name", "skill").show()

skills.groupBy("skill").count().orderBy(F.desc("count"), "skill").show()
