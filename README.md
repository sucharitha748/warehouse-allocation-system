# Warehouse Allocation System

A Spring Boot backend application for managing warehouse operations such as product management, inventory tracking, and warehouse allocation. The project provides RESTful APIs and uses H2 in-memory database.

---

## Features

- Product Management (Create, Read, Update, Delete)
- Warehouse Management
- Inventory Tracking
- RESTful APIs
- Exception Handling
- Input Validation
- Unit Testing using JUnit & Mockito
- H2 Database integration
- Swagger API documentation

---

## Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- JUnit 5
- Mockito
- Swagger / OpenAPI

---

## Project Structure

src/main/java/com/example/warehouse

- controller → REST APIs
- service → Business logic
- repository → Database operations
- entity → Database models
- dto → Data Transfer Objects
- exception → Custom exceptions
- config → Configuration files

---

## How to Run

### 1. Clone the project
git clone https://github.com/your-username/warehouse-allocation-system.git

### 2. Open in IDE
Import as Maven project (IntelliJ / STS / Eclipse)

### 3. Run application
mvn spring-boot:run

---

## Application URLs

- Base URL: http://localhost:8080

### H2 Database Console
http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:testdb  
Username: root
Password: Root@123

---

## API Endpoints

### Product APIs

- POST /api/products → Add product
- GET /api/products → Get all products
- GET /api/products/{id} → Get product by id
- PUT /api/products/{id} → Update product
- DELETE /api/products/{id} → Delete product

---

### Warehouse APIs

- POST /api/warehouses → Add warehouse
- GET /api/warehouses → Get all warehouses

---

### Inventory APIs

- POST /api/inventory → Add inventory
- GET /api/inventory → Get inventory details

---

## Run Tests

mvn test

---

## Swagger UI

http://localhost:8080/swagger-ui/index.html

---

## Mockito Warning Fix

If you see warning:
Mockito is self-attaching to enable inline-mock-maker

Add this dependency:

<dependency>
    <groupId>org.mockito</groupId>
    <artifactId>mockito-inline</artifactId>
    <scope>test</scope>
</dependency>

---

## Author

Sucharitha varikuti


---

## Future Enhancements

- JWT Authentication
- Role-based access control
- MySQL/PostgreSQL integration
- Docker support
- Cloud deployment