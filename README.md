# E-commerce Backend (Week 7 - Spring Data JPA)

Spring Boot 3.2 / Java 17 sample e-commerce backend with PostgreSQL, Flyway migrations, JPA entities/relationships, transactional services, and basic REST controllers.

## Stack
- Spring Boot 3.2, Java 17, Maven
- Spring Data JPA, Validation, Cache (ready), Actuator
- PostgreSQL + Flyway
- Testcontainers (declared for future tests)

## Quick start
```bash
# 1) start database
docker-compose up -d

# 2) run app
mvn spring-boot:run
```

Default DB config (see `src/main/resources/application.yml`):
- URL: `jdbc:postgresql://localhost:5432/ecommerce_db`
- User/Pass: `ecom / ecom`

Flyway migrations auto-run on startup:
- `V1__initial_schema.sql`
- `V2__seed_data.sql`
- `V3__add_indexes.sql`

## API (sample)
- `GET /api/products` (filters: name, categoryId, active, minPrice, maxPrice, paging)
- `GET /api/products/{id}`
- `POST /api/products`
- `GET /api/orders?userId=...`
- `GET /api/orders/{orderNumber}`
- `POST /api/orders` (with items)
- `PUT /api/orders/{orderId}/status?status=PAID|PENDING|SHIPPED|CANCELLED`
- `POST /api/payments/{orderId}`
- `GET /api/users`
- `GET /api/users/{id}`
- `POST /api/users`

## Entities & relationships
- `User`, `Category` (hierarchical), `Product`, `Order`, `OrderItem`, `Payment`
- Enums: `OrderStatus`, `PaymentStatus`, `UserRole`
- Auditing via `BaseEntity` (`created_at`, `updated_at`)

## Notes / next steps
- Add integration tests with Testcontainers (`@DataJpaTest`, services/controllers).
- Add authentication (Spring Security + JWT) if required.
- Optionally enable Redis caching and tune query logging.
