# 🏀 NBA Finals Ticket System (High-Performance API)

Run with one command: docker-compose up -d

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-green?style=flat-square)
![Redis](https://img.shields.io/badge/Redis-Caching-red?style=flat-square)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Optimistic%20Locking-blue?style=flat-square)
![Docker](https://img.shields.io/badge/Docker-Compose-blue?style=flat-square)

A High-Performance Ticket Booking API designed to handle **High Concurrency** (race conditions) and **High Traffic** (
latency) scenarios.

Built with **Hexagonal Architecture** (Ports & Adapters) to decouple business rules from infrastructure.

---

## ⚡ Key Engineering Challenges Solved

### 1. The Concurrency Problem (Overselling)

**Scenario:** 100 users try to buy the same "Seat A1" at the exact same millisecond.

* **Naive Solution:** Standard JPA `save()`. Result: The last update wins, overselling the seat.
* **My Solution:** Implemented **Optimistic Locking** with JPA `@Version`.
    * The database checks version consistency atomically on commit.
    * If a conflict is detected, the system throws a custom domain exception (`ConcurrentBookingException`) mapped to
      HTTP 409 (Conflict).
    * **Outcome:** Zero overselling in stress tests (50+ concurrent threads).

### 2. The Latency Problem (Database Saturation)

**Scenario:** 50,000 users refreshing the seat map simultaneously.

* **Naive Solution:** Query PostgreSQL on every request. Result: DB Crash.
* **My Solution:** Implemented **Cache-Aside Pattern** with **Redis**.
    * **Read:** Checks Redis first. Hits take <5ms. Misses populate the cache.
    * **Write:** When a seat is booked, the cache for that game is invalidated instantly to ensure consistency.
    * **Outcome:** 99% database load reduction on read-heavy traffic.

---

## 🏗️ Architecture (Hexagonal)

The system strictly separates the **Domain** (Business Logic) from **Infrastructure** (Spring/DB/Redis).

```text
src/main/java/com/manuhcuartas/nbaticketsystem
├── domain                 # 🟢 PURE JAVA (No Spring, No JPA)
│   ├── model              # Seat, Game (Rich Models)
│   ├── ports              # Interfaces (SeatRepositoryPort, SeatCachePort)
│   └── service            # SeatService (Business Rules)
└── infrastructure         # 🔴 FRAMEWORK & ADAPTERS
    ├── adapters
    │   ├── input          # REST Controllers
    │   └── output         # Persistence (Postgres) & Cache (Redis) adapters
    └── config             # Bean Configuration