#!/usr/bin/env bash
# Regeneriert src/main/java/replaydb/*.java aus proto/replaydb.proto.
# Voraussetzungen: protoc im PATH, protoc-gen-grpc-java im PATH oder GRPC_JAVA_PLUGIN gesetzt.
set -euo pipefail
cd "$(dirname "$0")/.."

PLUGIN="${GRPC_JAVA_PLUGIN:-protoc-gen-grpc-java}"

protoc -I proto \
  --plugin=protoc-gen-grpc-java="$PLUGIN" \
  --java_out=src/main/java \
  --grpc-java_out=src/main/java \
  replaydb.proto
