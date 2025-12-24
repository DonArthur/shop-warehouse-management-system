# Shop Warehouse Management System Project

A simple RESTful API for managing products in a warehouse.
The system supports basic CRUD operations and prevents selling items when stock is insufficient.

---

## Requirements
- Java 17+
- Maven
- Spring Boot

---

## Running the application
- Run the main Spring Boot application class
- Application starts on port 8080

---

## Database
- Default database: H2 in-memory
- H2 Console: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:testdb
- Username: sa
- Password: (leave empty)

---

## API Endpoints

| Method | Endpoint | Description |
|------|--------|-------------|
| POST | /api/products | Create a product |
| GET | /api/products | Get all products |
| GET | /api/products/{id} | Get product by ID |
| PUT | /api/products/{id} | Update product |
| PUT | /api/products/{id}/sell?amount={amount} | Reduce stock |
| DELETE | /api/products/{id} | Delete product |

---

## Business Rules
- Products cannot be sold if the available stock is insufficient.
- An error response is returned when attempting to sell more items than available.

---

## Design Decisions

### In-Memory Database
In-memory database is used in this application to keep it easy to run without external dependencies. This is appropriate for assessment and/or demonstration purposes.

### Layered Architecture
This application follow a clear separation of concerns using controller, service, and repository layers.

### DTO Usage
DTOs are used instead of exposing entities directly to allow future flexibility without impacting the persistence layer.

### Centralized Error Handling
A global exception handler is used to provide consistent error responses while keeping controllers focused on request handling.

### Focused Scope
This application is intentionally limited to the requirements of the assessment. Features such as authentication, pagination, and advanced transactions were omitted to keep the solution concise and relevant.
