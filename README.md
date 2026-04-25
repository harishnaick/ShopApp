# ShopSphere (Spring Boot + MySQL)

Beginner-friendly full-stack (backend-focused) e-commerce project using **Spring Boot**, **Spring Data JPA/Hibernate**, and **MySQL**, with simple REST APIs.

## Prerequisites

- Java 17+
- Maven 3.9+
- MySQL 8+

## Configure MySQL

Create a database:

```sql
CREATE DATABASE shopsphere_db;
```

Then update `src/main/resources/application.properties` if your username/password differ.

## Run

```bash
mvn spring-boot:run
```

App starts at `http://localhost:8080`.

## Quick API Test Flow (Beginner)

Demo users (seeded on startup):

- Admin: `admin@shopsphere.com` / `password123`
- User: `alice@shopsphere.com` / `password123`

1. Register
   - `POST /register`
2. Login (creates a server session)
   - `POST /login`
3. Browse products (public)
   - `GET /products`
4. Add to cart (logged in)
   - `POST /cart/items`
5. Place order (logged in)
   - `POST /orders`
6. Simulate payment (logged in)
   - `POST /payments/simulate?orderId=1`

Seed data is loaded from `src/main/resources/data.sql`.

## REST Endpoints (Summary)

### Auth / User

- `POST /register`
- `POST /login`
- `POST /logout`

### Products

- `GET /products`
- `POST /products` (ADMIN)
- `PUT /products/{id}` (ADMIN)
- `DELETE /products/{id}` (ADMIN)

### Cart (logged in)

- `POST /cart/items`
- `GET /cart`
- `DELETE /cart/items/{productId}`

### Orders (logged in)

- `POST /orders`
- `GET /orders`

### Payment (logged in)

- `POST /payments/simulate?orderId={id}`

### Admin

- `GET /admin/users` (ADMIN)
- `GET /admin/orders` (ADMIN)

