# grpc-banque-service

A Java gRPC currency-conversion service that demonstrates the four gRPC communication models (unary, server streaming, client streaming, bidirectional streaming), with blocking and asynchronous client stubs.

Built as a practical lab (TP) for the Service Oriented Computing course at ENICarthage.

## Tech stack

- Java 17
- Maven
- gRPC 1.58.0 and Protocol Buffers 3 (proto3)
- `protoc-jar-maven-plugin` (generates the stubs at build time)

## The four RPCs

| RPC | Model | Behaviour |
|---|---|---|
| `convert` | Unary | One request, one response (`montant * 3.4`) |
| `getcurrencyStream` | Server streaming | One request, 10 responses (one per second) |
| `performcurrency` | Client streaming | Many amounts sent by the client, one total returned |
| `fullcurrencyStream` | Bidirectional streaming | One response per message received, both directions at once |

The contract is defined in `banque.proto`, shared by the server and the client.

## Project structure

```
.
├── GrpcServer/
│   ├── pom.xml
│   └── src/main/
│       ├── resources/banque.proto
│       └── java/org/example/
│           ├── server/GrpcServer.java          # starts the server on port 9292
│           └── webservice/ServiceGrpc.java     # implements the 4 RPCs
└── GrpcClient/
    ├── pom.xml
    └── src/main/
        ├── resources/banque.proto              # same contract as the server
        └── java/org/example/
            ├── banqueclientgrpc.java           # blocking stub, unary
            ├── banqueclientgrpc2.java          # async stub, unary
            ├── banqueclientgrpc3.java          # server streaming
            ├── banqueclientgrpc4.java          # client streaming
            └── banqueclientgrpc5.java          # bidirectional streaming
```

## Prerequisites

- JDK 17 or newer
- Maven 3.8+
- Internet access on the first build (Maven downloads protoc and the gRPC plugin; the first build can take a few minutes)

## Build

The Java stubs (`Banque.java`, `banqueServiceGrpc.java`) are generated from `banque.proto` and are not committed, so build both projects once after cloning.

```powershell
cd GrpcServer
mvn clean package
cd ..\GrpcClient
mvn clean package
```

On Linux/macOS use `/` instead of `\`. In IntelliJ you can instead open each folder as a Maven project and run `validate` then `package` from the Lifecycle panel.

## Run

Use two terminals. Start the server first and leave it running.

**Terminal 1: the server (port 9292)**

```powershell
cd GrpcServer
mvn exec:java "-Dexec.mainClass=org.example.server.GrpcServer"
```

```
Serveur gRPC démarré sur le port 9292...
```

**Terminal 2: a client**

```powershell
cd GrpcClient
mvn exec:java "-Dexec.mainClass=org.example.banqueclientgrpc"
```

Run the other clients by changing the class name:

```powershell
mvn exec:java "-Dexec.mainClass=org.example.banqueclientgrpc2"
mvn exec:java "-Dexec.mainClass=org.example.banqueclientgrpc3"
mvn exec:java "-Dexec.mainClass=org.example.banqueclientgrpc4"
mvn exec:java "-Dexec.mainClass=org.example.banqueclientgrpc5"
```

Notes:

- The quotes around `-Dexec.mainClass=...` are required on Windows PowerShell.
- Clients 2 to 5 call `System.in.read()` to stay alive while callbacks arrive. Press Enter to quit them.
- When a client exits you may see `[WARNING] thread ... will linger` messages from Netty threads. They are harmless. To hide them, add `"-Dexec.cleanupDaemonThreads=false"` to the command.
- If a client prints `UNAVAILABLE: io exception ... Connection refused`, the server is not running yet.

## Results

### 1. Unary, blocking stub (`banqueclientgrpc`)

Converts 50000 Euro to dinar (rate 3.4):

```
currencyfrom: "Euro"
currencyto: "dinar"
montant: 50000.0
result: 170000.0
```

### 2. Unary, async stub (`banqueclientgrpc2`)

Same call with the non-blocking stub. The message "Encore à lire.......?" prints before the response arrives, which shows the call did not block:

```
Encore à lire.......?
---------------------------
currencyfrom: "Euro"
currencyto: "dinar"
montant: 50000.0
result: 170000.0

---------------------------
Fin.........
```

### 3. Server streaming (`banqueclientgrpc3`)

One request, then the server pushes 10 responses, one per second (results are random), then closes the stream:

```
Encore à lire.......?
----------------------
currencyfrom: "Euro"
currencyto: "dinar"
montant: 50000.0
result: 3146402.015816867

----------------------
----------------------
currencyfrom: "Euro"
currencyto: "dinar"
montant: 50000.0
result: 4232029.952445857

----------------------
... (8 more responses)
----------------------
currencyfrom: "Euro"
currencyto: "dinar"
montant: 50000.0
result: 2870586.960654696

----------------------
Fin.
```

### 4. Client streaming (`banqueclientgrpc4`)

The client sends 10 random amounts (one per second). After `onCompleted()` the server returns a single response containing the sum:

```
Encore à lire.......?

==========> Counter=0
==========> Counter=1
==========> Counter=2
==========> Counter=3
==========> Counter=4
==========> Counter=5
==========> Counter=6
==========> Counter=7
==========> Counter=8
==========> Counter=9
----------------------------
result: 5.643875055531239

----------------------------
Fin-----
```

### 5. Bidirectional streaming (`banqueclientgrpc5`)

For each message the client sends, the server immediately answers, with both directions open at the same time:

```
Encore à lire.......?
==========> Counter=0
----------------------------
result: 0.1799775388022371

----------------------------
==========> Counter=1
----------------------------
result: 0.36675250851220065

----------------------------
...
==========> Counter=9
----------------------------
result: 0.08114676005893001

----------------------------
Fin-----
```

### Summary

| Client | RPC model | Messages sent | Messages received |
|---|---|---|---|
| `banqueclientgrpc` / `2` | Unary | 1 | 1 |
| `banqueclientgrpc3` | Server streaming | 1 | 10 |
| `banqueclientgrpc4` | Client streaming | 10 | 1 (the sum) |
| `banqueclientgrpc5` | Bidirectional streaming | 10 | 10 |

## Testing without writing a client

Use [BloomRPC](https://github.com/bloomrpc/bloomrpc), Postman, or grpcurl:

1. Load `banque.proto`.
2. Set the address to `localhost:9292`.
3. Call a method with a JSON body such as:

```json
{ "currencyfrom": "dinar", "currencyto": "euro", "montant": 1000 }
```

## Notes

- Connections use plaintext (no TLS): fine for a local lab, not for production.
- The conversion rate is a fixed constant (3.4) and the streaming results are random, since the goal is to demonstrate the communication models, not real exchange rates.
- Generated code goes to `org.example.stub` (set by `java_package` in the proto file) and is git-ignored.

## License

Educational project. Add a license of your choice (MIT is a common default).