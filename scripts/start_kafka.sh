#!/usr/bin/env bash
# Starts a single Kafka 3.9.2 broker on localhost:9092 (KRaft mode, no ZooKeeper)
# and creates the topics used in Section 20.10: orders (3 partitions) and orders_dead_letter.
# Usage: scripts/start_kafka.sh        Stop it with: $KAFKA_HOME/bin/kafka-server-stop.sh
set -euo pipefail
KAFKA_HOME="${KAFKA_HOME:-$HOME/kafka_2.13-3.9.2}"
if [ ! -d "$KAFKA_HOME" ]; then
  curl -sSfL https://archive.apache.org/dist/kafka/3.9.2/kafka_2.13-3.9.2.tgz | tar xz -C "$(dirname "$KAFKA_HOME")"
fi
cd "$KAFKA_HOME"
if [ ! -f /tmp/kraft-combined-logs/meta.properties ]; then
  bin/kafka-storage.sh format -t "$(bin/kafka-storage.sh random-uuid)" -c config/kraft/server.properties
fi
nohup bin/kafka-server-start.sh config/kraft/server.properties > /tmp/kafka.log 2>&1 &
sleep 10
bin/kafka-topics.sh --bootstrap-server localhost:9092 --create --if-not-exists --topic orders --partitions 3
bin/kafka-topics.sh --bootstrap-server localhost:9092 --create --if-not-exists --topic orders_dead_letter --partitions 1
echo "Kafka is running on localhost:9092"
