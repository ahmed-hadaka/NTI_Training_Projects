# Bank Management REST API

Complete Spring Boot 3 / Java 17 / Spring Data JPA project built around production JPA best practices:

- **`BigDecimal`** (`precision = 19, scale = 2`) for monetary values
- **Optimistic locking (`@Version`)** on `Account` + **deadlock-safe ordered pessimistic locking (`@Lock(PESSIMISTIC_WRITE)`)** on fund transfers
- **JPA Auditing** (`createdAt`, `updatedAt`, `createdBy`, `updatedBy` using `Instant`)
- **Specifications** (`JpaSpecificationExecutor`) for dynamic, paginated account filtering (never calling unbounded `findAll()`)
- **Projections & Java `record` DTOs** — lazy JPA entities are never returned from controllers
- **`@EntityGraph`** on transfer lookups to prevent N+1 queries (`spring.jpa.open-in-view=false`)
- **PostgreSQL profile** (`application-prod.yml` + `docker-compose.yml`) so you don't rely solely on H2

## Quick Start (H2 in-memory DB)

```bash
mvn spring-boot:run
```

H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:bankdb`, user: `sa`, password: empty).

## Run with PostgreSQL

```bash
docker compose up -d
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

## Run Tests

```bash
mvn test
```

## REST Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/accounts` | Create an account |
| `GET` | `/api/accounts/{id}` | Retrieve an account |
| `GET` | `/api/accounts?status=ACTIVE&page=0&size=10` | Search accounts with pagination & optional `minBalance`/`maxBalance` |
| `GET` | `/api/accounts/search?owner=mona` | Search accounts by owner (paginated projection) |
| `POST` | `/api/transfers` | Transfer funds transactionally |
| `GET` | `/api/transfers/{id}` | Retrieve transfer details |

### Example `curl` Requests

```bash
# 1. Create two accounts
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{"owner": "Mona Hassan", "accountNumber": "EG-1001", "initialBalance": 1500.00}'

curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{"owner": "Omar Ali", "accountNumber": "EG-1002", "initialBalance": 500.00}'

# 2. Retrieve an account
curl http://localhost:8080/api/accounts/1

# 3. Search with pagination & status filter
curl "http://localhost:8080/api/accounts?status=ACTIVE&page=0&size=10"

# 4. Search by owner
curl "http://localhost:8080/api/accounts/search?owner=mona"

# 5. Transfer funds transactionally
curl -X POST http://localhost:8080/api/transfers \
  -H "Content-Type: application/json" \
  -d '{"fromAccountId": 1, "toAccountId": 2, "amount": 250.00, "description": "Invoice #42"}'

# 6. Retrieve transfer details
curl http://localhost:8080/api/transfers/1
```
