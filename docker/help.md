docker exec -it kafka-dev kafka-topics.sh --create \
--topic request-topic \
--bootstrap-server localhost:9092 \
--partitions 1 --replication-factor 1