# Production Spark: Book Code

Code for *Production Spark: Scala, PySpark and Hive for Data Engineers* by Subramanian Venkataraman. Available on Amazon: 
[Kindle](https://www.amazon.com/dp/B0HY5V95QZ), 
[paperback](https://www.amazon.com/dp/B0HY6KRTX7) and 
[hardcover](https://www.amazon.com/dp/B0HY5YKD8J).

This repository has the code of every listing in the book, the output of running it, and the full Spark shell session for each chapter.

All 403 listings (305 in the chapters and 98 in the appendices) were run on the versions below. [VALIDATION.md](VALIDATION.md) lists every listing with its result: 397 passed, and 6 were fixed in the book and here.

| Software | Version used |
|---|---|
| Apache Spark | 4.2.0 |
| Scala | 2.13.18 (the version Spark 4 is built with) |
| Java | 21 (17 also works) |
| Python | 3.11 for Part III (3.10 or later works) |
| Delta Lake | 4.4.0 for Chapters 19 and 20 |
| Apache Iceberg | 1.12.0 for Section 19.9, on Spark 4.1.4 |
| Apache Hudi | 1.2.1 for Section 19.10, on Spark 4.1.4 |
| Apache Kafka | 3.9.2 broker for Section 20.10 |

## Free Spark cheat sheet, questions and errata

- **Free cheat sheet:** email craftingeffectiveprompts@gmail.com with the subject "Spark cheat sheet", and you will get a one-page Spark cheat sheet with Scala and PySpark side by side, plus Hive, Delta Lake and Kafka streaming.
- **Questions:** ask in this repository's [Discussions](../../discussions) tab, or email the address above.
- **Found a mistake?** See [ERRATA.md](ERRATA.md) for known corrections, and tell us about new ones by email or in Discussions.

## Layout

```
README.md
ERRATA.md                     corrections found after printing
VALIDATION.md                 result of every listing
part1-scala/                  chapters 1 to 7
part2-spark/                  chapters 8 to 21
part3-pyspark-databricks/     chapters 22 to 25
part4-hive/                   chapters 26 to 29
appendices/                   appendices A to C
scripts/                      scripts to run a chapter yourself
```

Each part has one folder per chapter, such as `part2-spark/ch14-partitioning-and-shuffles/`. In a chapter folder:

- `ch14_03_coalesce.scala` is the listing, with the same name as its File: label in the book.
- `ch14_03_coalesce.scala.out.txt` is what the listing printed when we ran it.
- `console.log` (Scala chapters) is the complete Spark shell session for the chapter.
- `ch23_notebook.ipynb` (Part III) has all listings of the chapter as a Jupyter notebook, with their results. You can import it into Databricks.

Chapter 18 has no runnable listings, so it has no folder.

The appendices follow the same layout, one folder per appendix, such as `appendices/appc-spark-interview-preparation/`. All appendix listings are Scala.

## Running the Scala listings

The listings of a chapter build on each other, so run them in order in one Spark shell. You can paste them one by one with `:paste`, or run the whole chapter:

```
scripts/run_scala_chapter.sh part2-spark/ch14-partitioning-and-shuffles
```

Chapter 19 needs the Delta Lake library. Pass the options from Section 19.2 through SPARK_SHELL_OPTS:

```
SPARK_SHELL_OPTS='--packages io.delta:delta-spark_2.13:4.4.0 --conf spark.sql.extensions=io.delta.sql.DeltaSparkSessionExtension --conf spark.sql.catalog.spark_catalog=org.apache.spark.sql.delta.catalog.DeltaCatalog' \
  scripts/run_scala_chapter.sh part2-spark/ch19-delta-lake
```

Listings ch19_01 to ch19_09 are the Delta Lake ones. The Iceberg (ch19_10 to ch19_13) and Hudi (ch19_14 to ch19_16) listings each run in their own shell. Neither project has a release for Spark 4.2 yet, so run them with Spark 4.1:

```
SPARK_SHELL_OPTS='--packages org.apache.iceberg:iceberg-spark-runtime-4.1_2.13:1.12.0 --conf spark.sql.extensions=org.apache.iceberg.spark.extensions.IcebergSparkSessionExtensions --conf spark.sql.catalog.local=org.apache.iceberg.spark.SparkCatalog --conf spark.sql.catalog.local.type=hadoop --conf spark.sql.catalog.local.warehouse=/tmp/bookstore/iceberg' \
  FILES='ch19_1[0-3]*' scripts/run_scala_chapter.sh part2-spark/ch19-delta-lake

SPARK_SHELL_OPTS='--packages org.apache.hudi:hudi-spark4.1-bundle_2.13:1.2.1 --conf spark.serializer=org.apache.spark.serializer.KryoSerializer --conf spark.sql.extensions=org.apache.spark.sql.hudi.HoodieSparkSessionExtension --conf spark.sql.catalog.spark_catalog=org.apache.spark.sql.hudi.catalog.HoodieCatalog' \
  FILES='ch19_1[4-6]*' scripts/run_scala_chapter.sh part2-spark/ch19-delta-lake
```

The Kafka listings of Chapter 20 (ch20_07 to ch20_12) need a Kafka broker on localhost:9092. `scripts/start_kafka.sh` downloads Kafka 3.9.2, starts one broker and creates the two topics. Then:

```
scripts/start_kafka.sh
SPARK_SHELL_OPTS='--packages org.apache.spark:spark-sql-kafka-0-10_2.13:4.2.0,io.delta:delta-spark_2.13:4.4.0 --conf spark.sql.extensions=io.delta.sql.DeltaSparkSessionExtension --conf spark.sql.catalog.spark_catalog=org.apache.spark.sql.delta.catalog.DeltaCatalog' \
  FILES='ch20_0[7-9]* ch20_1*' scripts/run_scala_chapter.sh part2-spark/ch20-structured-streaming
```

Chapters 26 to 28 share the Hive tables of the `bookstore_hr` database. Run them one after another from the same folder.

## Running the PySpark listings

On Databricks, import the chapter notebook. To run locally:

```
pip install pyspark==4.2.0 pandas pyarrow
python scripts/run_pyspark_chapter.py part3-pyspark-databricks/ch23-pyspark-dataframe-essentials
```

The script creates `spark` and makes `display(df)` print the DataFrame, as on Databricks. The listings write their files under `/tmp/bookstore` instead of a Databricks volume.

## Output that may differ on your computer

A few outputs depend on thread timing or on rows that have the same sort key, such as the order of messages printed by threads in Chapter 6. The book marks these, and VALIDATION.md notes each one.
