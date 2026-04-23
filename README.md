# 🚦 Rate Limiter - Low Level Design (Java)

## 📌 Overview

This project implements a scalable and extensible **Rate Limiter** using the **Token Bucket Algorithm**.

It is designed with clean architecture and supports:

* Per API rate limiting
* Per user throttling
* Thread-safe operations
* Extensible strategy design

---

## 🧠 Design

### Key Components

* `RateLimiterClient` → Entry point
* `RateLimiterFactory` → Creates and caches limiters
* `IRateLimiter` → Strategy interface
* `TokenBucketRateLimiter` → Algorithm implementation
* `Bucket` → Core token bucket logic

---

## ⚙️ Features

* O(1) request handling
* Thread-safe using ConcurrentHashMap + synchronization
* Configurable rate limits per API
* Supports burst traffic

---

## 🏗️ Future Improvements

* Sliding Window algorithm
* Distributed rate limiting using Redis
* Bucket eviction (memory optimization)
* Lock-free implementation

---

## 🧪 Example

```java
RateLimiterClient client = new RateLimiterClient();
client.configure("/payments", 5, 5);

boolean allowed = client.allow("/payments", "user1");
```

---

## 📚 Concepts Used

* Low Level Design (LLD)
* Strategy Pattern
* Factory Pattern
* Token Bucket Algorithm
* Concurrency (Java)

---
