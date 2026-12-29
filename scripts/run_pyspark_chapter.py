"""Runs every PySpark listing of one chapter locally, in book order, in one
Spark session, and writes each listing's output to <listing>.py.out.txt.

Usage:  python scripts/run_pyspark_chapter.py part3-pyspark-databricks/ch23-pyspark-dataframe-essentials
Needs:  pip install pyspark==4.2.0 pandas pyarrow

On Databricks, `spark` and `display` already exist. Here we create them, and
display(df) prints the DataFrame with df.show(truncate=False).
"""
import contextlib
import glob
import io
import os
import sys
import traceback

from pyspark.sql import SparkSession

os.environ.setdefault("PYSPARK_PYTHON", sys.executable)
spark = SparkSession.builder.master("local[4]").config("spark.ui.enabled", "false").getOrCreate()
spark.sparkContext.setLogLevel("ERROR")

chapter = sys.argv[1]
namespace = {
    "spark": spark,
    "sc": spark.sparkContext,
    "display": lambda df, *a, **k: df.show(truncate=False),
}
failed = 0
for path in sorted(glob.glob(os.path.join(chapter, "ch*.py"))):
    out = io.StringIO()
    try:
        with contextlib.redirect_stdout(out):
            exec(compile(open(path).read(), path, "exec"), namespace)
        status = "ok"
    except Exception:
        out.write(traceback.format_exc())
        status = "FAILED"
        failed += 1
    with open(path + ".out.txt", "w") as f:
        f.write(out.getvalue().rstrip() + "\n")
    print(f"{status:6} {os.path.basename(path)}")
sys.exit(1 if failed else 0)
