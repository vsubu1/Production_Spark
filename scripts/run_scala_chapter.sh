#!/usr/bin/env bash
# Runs every Scala listing of one chapter in a single Spark shell session,
# in book order, and saves the session to console.log in that chapter folder.
#
# Usage:   scripts/run_scala_chapter.sh part2-spark/ch14-partitioning-and-shuffles
# Needs:   spark-shell on the PATH (Spark 4.2, Scala 2.13, Java 17 or 21)
#
# The listings of a chapter build on each other, so they run in one session.
# Chapters 26 to 28 share the Hive tables of the bookstore_hr database, so run
# them one after another with the same WORK_DIR (default: ./work).
# Extra spark-shell options, such as the Delta Lake package for chapter 19,
# go in SPARK_SHELL_OPTS. To run only some listings, set FILES to a pattern,
# or several patterns separated by spaces, such as FILES='ch19_1[0-3]*' for
# the Iceberg listings of chapter 19.
set -euo pipefail

dir="$(cd "$1" && pwd)"
work="${WORK_DIR:-$PWD/work}"
mkdir -p "$work"
driver="$(mktemp)"

for f in $(for p in ${FILES:-*.scala}; do ls "$dir"/$p; done | grep "\.scala$" | sort -u); do
  echo ":paste $f" >> "$driver"
  # A listing that defines an object with a main method is run explicitly.
  if grep -q "def main(" "$f"; then
    obj="$(grep -oP 'object \K\w+' "$f" | head -1)"
    echo "$obj.main(Array())" >> "$driver"
  fi
done
echo ":quit" >> "$driver"

(cd "$work" && spark-shell --master "local[4]" --conf spark.ui.enabled=false ${SPARK_SHELL_OPTS:-} < "$driver") \
  | tee "$dir/console.log"
rm -f "$driver"
