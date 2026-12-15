# Enterprise Order Management System

A runnable portfolio full-stack application built with **React + Java 21 + Spring Boot + Spring Data JPA**. It demonstrates product catalogue, customer registration, order creation, inventory deduction, and order status updates.

> Educational portfolio demo using synthetic data and local H2 by default. Payment is represented as PENDING; there is no real payment integration, authentication, or production deployment.

## Prerequisites
- Java 21 and Maven 3.9+
- Node.js 20+

## Start backend
From repository root:
```bash
mvn spring-boot:run
```
API: http://localhost:8080/api  
H2 console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:ordersdb`, user `sa`, blank password).

Optional MySQL configuration: create a database, then set `DB_URL`, `DB_USER`, and `DB_PASSWORD` environment variables before running Maven. Example URL: `jdbc:mysql://localhost:3306/orders`.

## Start frontend
In a second terminal:
```bash
cd frontend
npm install
npm run dev
```
Open http://localhost:5173.

## First-use workflow
1. Open the Customers tab and register a customer.
2. Open Products and add a product with a unique SKU and available stock.
3. Return to Orders and place an order.
4. The backend validates stock and deducts inventory transactionally.
5. Change order status to PROCESSING, SHIPPED, DELIVERED, or CANCELLED. Cancellation restores the reserved quantities.

## API
- `GET/POST /api/products`; `PUT/DELETE /api/products/{id}`
- `GET/POST /api/customers`
- `GET/POST /api/orders`; `GET /api/orders/{id}`
- `PATCH /api/orders/{id}/status` with `{"status":"SHIPPED"}`

Create order body:
```json
{"customerId":1,"items":[{"productId":1,"quantity":2}]}
```

## Structure
- `src/main/java`: Spring Boot controllers, domain entities, repositories and service layer
- `src/main/resources/application.properties`: H2 default configuration; environment-based DB settings
- `frontend/`: React + Vite single-page app
- `architecture/`, `api/`, `database/`, `docs/`: architecture artefacts and design rationale

## Known limitations
This is a deliberately compact monolithic reference implementation. Before production use, add authentication/authorization, DTO response models, pagination, optimistic locking for stock, idempotency, payment provider integration, event-driven fulfilment, Flyway migrations, observability, CI, security hardening and integration tests. The sample is not production-ready.
