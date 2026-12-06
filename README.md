# Problems

A collection of Java implementations for common system-design and coding problems. Each problem is maintained as a separate Maven module.

## Modules

| Module | Description |
| --- | --- |
| [`snake-and-ladder`](./snake-and-ladder) | Snake and Ladder game with a board, players, snakes, ladders, and automatic or manual dice implementations. |
| [`parking-lot`](./parking-lot) | Parking lot management for multiple vehicle types, slot allocation, occupancy tracking, receipts, and parking exceptions. |
| [`splitwise`](./splitwise) | Expense-sharing application supporting groups, users, participants, and even, percentage, or manual split strategies. |
| [`lru-cache`](./lru-cache) | LRU cache implementation with key data, cache eviction, scheduled expiration, and data sweeping. |
| [`in-memory-sql-db`](./in-memory-sql-db) | Lightweight in-memory SQL-style database with tables, rows, column metadata, constraints, and filters. |
| [`buy-now-pay-later`](./buy-now-pay-later) | Buy-now-pay-later service with users, purchases, dues, installments, statuses, validation, and payment handling. |

## Tech Stack

- Java 21
- Apache Maven
- Lombok

## Prerequisites

- JDK 21
- Maven 3.8 or later

Verify the installation:

```bash
java -version
mvn -version