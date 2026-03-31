# 🚀 Spring Boot + Redis Caching — Learning Project

A hands-on learning project to understand **Redis as a caching layer** in a Spring Boot application.  
Implements the **Cache-Aside pattern** — check Redis first, fall back to PostgreSQL on a cache miss, then store in Redis with a TTL.

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Backend | Spring Boot 3.4.4 |
| Language | Java 21 |
| Cache | Redis |
| Database | PostgreSQL |
| ORM | Spring Data JPA |
| Serialization | Jackson (JSON) |

---

## 💡 How It Works

```
GET /task/{id}
       │
       ▼
  Check Redis Cache
       │
  ┌────┴────┐
  │         │
HIT        MISS
  │         │
  │         ▼
  │    Fetch from PostgreSQL DB
  │         │
  │         ▼
  │    Store in Redis (TTL: 5 min)
  │         │
  └────┬────┘
       │
       ▼
  Return Response
```

1. **Cache Hit** → Data is returned directly from Redis (**fast**)
2. **Cache Miss** → Data is fetched from PostgreSQL, cached in Redis, then returned

---

## ⚙️ Key Implementation Details

### RedisTemplate Configuration (`RedisConfig.java`)
- Keys serialized as **Strings**
- Values serialized as **JSON** using `Jackson2JsonRedisSerializer`
- `JavaTimeModule` registered to handle `LocalDate` / `LocalDateTime`
- `DefaultTyping` enabled so objects deserialize back to their correct Java type

### Cache-Aside Logic (`TaskService.java`)
- Checks Redis for `task_<id>` key before hitting the DB
- On cache miss: fetches from DB → stores in Redis with **5-minute TTL**
- Console logs clearly indicate the source: `Fetched from DB` or `Fetched from Redis Cache`

---

## 📸 Demo

### ✅ API Response (Postman)
![Postman response](Screenshots/Postman%20response.png)

---

### 🗄️ Cache Miss — Fetched from DB (first request)
![Data Fetched from DB](Screenshots/Data%20Fetched%20from%20DB.png)

---

### ⚡ Cache Hit — Fetched from Redis (subsequent request)
![Data Fetched from Redis cache](Screenshots/Data%20Fetched%20from%20Redis%20cache.png)

---

### 🔴 Redis CLI — Cached JSON in Redis
![Redis CLI](Screenshots/redis-cli.png)

---

## 🏃 Running Locally

### Prerequisites
- Java 21
- Maven
- PostgreSQL running
- Redis running (Docker recommended)

### Start Redis via Docker
```bash
docker run -d --name redis -p 6379:6379 redis
```

### Run the app
```bash
./mvnw spring-boot:run
```

### Test the endpoint
```
GET http://localhost:8080/task/{id}
```
Call it **twice** — watch the console switch from `Fetched from DB` → `Fetched from Redis Cache`.

### Inspect Redis directly
```bash
docker exec -it redis redis-cli
KEYS *
GET task_<id>
TTL task_<id>
```

---

## 📚 What I Learned

- How the **Cache-Aside pattern** works in practice
- Configuring `RedisTemplate` with custom JSON serialization
- Handling Java Time types (`LocalDate`, `LocalDateTime`) in Redis
- Setting TTL for automatic cache expiry
- The difference between binary and JSON storage in Redis
