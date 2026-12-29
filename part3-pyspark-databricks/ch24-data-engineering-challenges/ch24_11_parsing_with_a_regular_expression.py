LOG_PATTERN = r'^(\S+) \S+ \S+ \[([^\]]+)\] "(\S+) (\S+) (\S+)" (\d{3}) (\d+|-) "([^"]*)" "([^"]*)"$'

def group(n):
    return F.regexp_extract("value", LOG_PATTERN, n)

logs = raw_logs.select(
    group(1).alias("ip"),
    F.try_to_timestamp(group(2), F.lit("dd/MMM/yyyy:HH:mm:ss Z")).alias("time"),
    group(3).alias("method"),
    group(4).alias("path"),
    group(6).try_cast("int").alias("status"),
    group(7).try_cast("long").alias("bytes"),
    group(9).alias("user_agent"),
    F.col("value").alias("raw"))

logs.select("ip", "time", "method", "path", "status", "bytes").show(truncate=False)
