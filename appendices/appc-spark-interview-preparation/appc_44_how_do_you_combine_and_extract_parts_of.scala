orders.select($"title",
  concat_ws(" | ", $"city", $"title").as("label"),
  upper(substring($"title", 1, 3)).as("prefix")).distinct().orderBy("label").show(false)
