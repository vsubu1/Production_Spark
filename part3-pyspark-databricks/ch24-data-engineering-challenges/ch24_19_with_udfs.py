from datetime import datetime
from pyspark.sql.types import IntegerType, StringType

@F.udf(returnType=StringType())
def province_of(code):
    return code.split("-")[0] if code else None

@F.udf(returnType=StringType())
def city_of(code):
    return code.split("-")[1] if code and "-" in code else None

@F.udf(returnType=IntegerType())
def contract_days(start, end):
    if start is None or end is None:
        return None
    fmt = "%Y-%m-%d %H:%M:%S"
    start_date = datetime.strptime(start, fmt).date()
    end_date = datetime.strptime(end, fmt).date()
    return (end_date - start_date).days

with_udfs = contracts.select(
    "contract_id",
    province_of("store_code").alias("province"),
    city_of("store_code").alias("city"),
    contract_days("start_time", "end_time").alias("days"))

with_udfs.show()
