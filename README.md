# replaydb-api-java

Java-gRPC-Client für [replaydb](https://github.com/replay-db/replaydb) —
generiert mit `protoc` und dem grpc-java-Plugin aus
[`proto/replaydb.proto`](proto/replaydb.proto).

## Installation

Maven:

```xml
<dependency>
  <groupId>io.github.replay-db</groupId>
  <artifactId>replaydb-api-java</artifactId>
  <version>0.1.0</version>
</dependency>
```

## Verwendung

```java
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import replaydb.AppendRequest;
import replaydb.NewEvent;
import replaydb.ReplayDBGrpc;
import replaydb.StreamAppend;

public class Example {
  public static void main(String[] args) {
    ManagedChannel channel = ManagedChannelBuilder
        .forAddress("localhost", 50051)
        .usePlaintext()
        .build();
    ReplayDBGrpc.ReplayDBBlockingStub stub = ReplayDBGrpc.newBlockingStub(channel);

    // Events an einen Stream anfügen
    AppendRequest request = AppendRequest.newBuilder()
        .addAppends(StreamAppend.newBuilder()
            .setStream("user-123")
            .addEvents(NewEvent.newBuilder()
                .setEventId(com.google.protobuf.ByteString.copyFrom(
                    UuidAdapter.bytes(UUID.randomUUID())))
                .setEventType("user.registered.v1")
                .setPayload(com.google.protobuf.ByteString.copyFrom(
                    "{\"name\":\"Ada\"}", StandardCharsets.UTF_8))))
        .build();
    AppendResponse response = stub.append(request);
    System.out.println("committet bis global_seq " + response.getLastGlobalSeq());
    channel.shutdown();
  }

  private static byte[] bytes(java.util.UUID id) {
    java.nio.ByteBuffer buf = java.nio.ByteBuffer.allocate(16);
    buf.putLong(id.getMostSignificantBits());
    buf.putLong(id.getLeastSignificantBits());
    return buf.array();
  }
}
```

## Umfang

Das Paket enthält `ReplayDBGrpc` (Client- und Server-Stubs) sowie alle
Message-Typen der replaydb-gRPC-API (Event-Store, Subscribe-Protokoll,
Named Subscriptions, Projektionen, Read-Model-Query, Snapshots, Admin).

## Regenerieren

Die Stubs werden beim Release des Hauptrepos automatisch neu generiert, wenn
sich `replaydb.proto` geändert hat (Workflow `SDK-Sync` im
[Hauptrepo](https://github.com/replay-db/replaydb)). Die Generator-Logik liegt
zentral im Hauptrepo (`scripts/generate-sdks.sh`), nicht in diesem Repo.
Manuell aus einem Hauptrepo-Checkout:

```sh
bash scripts/generate-sdks.sh generate java <pfad-zu-diesem-checkout>
# Voraussetzung: protoc im PATH, protoc-gen-grpc-java im PATH oder $GRPC_JAVA_PLUGIN
```

## Versionierung

Dieses Paket folgt der API-Version des Servers (0.1.0).
