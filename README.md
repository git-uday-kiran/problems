# Problems — Low-Level Design & Machine Coding in Java

Timed machine-coding practice (≈90-minute rounds) in Java 21. Each problem is a separate Maven module with a runnable `main` that demonstrates the core flows, including rejection cases.

## Modules

| Module | What it models | Design highlights | Status |
| --- | --- | --- | --- |
| [`snake-and-ladder`](./snake-and-ladder) | Multiplayer board game | Board with snakes/ladders, pluggable dice (automatic / manual input) | Complete |
| [`parking-lot`](./parking-lot) | Multi-type parking with fees | Slot allocation per vehicle type, one lock per vehicle type, receipts with fee calculation, injected `Clock` | Complete |
| [`splitwise`](./splitwise) | Group expense sharing | Split rules (equal / percentage / exact) as a Strategy, balances per pair of users | Complete |
| [`lru-cache`](./lru-cache) | Thread-safe LRU cache with TTL | One `ReentrantLock` + access-ordered `LinkedHashMap` (in an LRU, `get()` is a write), background TTL sweeper on the same lock, overflow-safe expiry, concurrency tests with `CountDownLatch`; plus experiments on `CopyOnWriteArrayList` and `AtomicReference` snapshots | Complete |
| [`in-memory-sql-db`](./in-memory-sql-db) | SQL-like in-memory database (Java API, no parsing) | Typed columns with pluggable constraints (required, max length, range), composable filters (`eq`, `and`, `or`), insert / select / update / delete | Core complete |
| [`buy-now-pay-later`](./buy-now-pay-later) | BNPL credit service | Credit limit vs outstanding, purchases split into monthly installments, oldest-first partial repayment, overDues by date, overdue-based blocking | In progress |

## Tech stack
- Java 21
- Apache Maven
- Lombok

## Run a module

```bash
# build one module
mvn -q -pl lru-cache -am compile

# run its main class
java -cp lru-cache/target/classes problems.lru_cache.Main
```

| Module | Main class |
| --- | --- |
| snake-and-ladder | `problems.snake_and_ladder.SnakeLadderApplication` |
| parking-lot | `problems.parking_lot.ParkingLotApplication` |
| splitwise | `problems.splitwise.Main` |
| lru-cache | `problems.lru_cache.Main` |
| in-memory-sql-db | `problems.in_memory_sql_db.Main` |
| buy-now-pay-later | `problems.buy_now_pay_later.Main` |

## Approach
Each problem follows the same routine: scope the must-have features, model entities (every "find by X" gets a map keyed by X), write the two core flows, isolate the rules that vary behind interfaces, then build the core and a running `main` before any extras.
