# Computer Club Management REST API

## Project Overview

This project is a backend RESTful API for managing a computer club. It
allows administrators to manage accounts and computers, and clients to
start and end computer usage sessions.

The system is implemented using **Spring Boot**, **Maven**, and
**JDBC**, and follows modern backend architecture principles including
**SOLID**, **Design Patterns**, and **Component Principles**.

This project was developed as an **Endterm Project** and integrates
concepts from previous assignments (OOP, SOLID, JDBC).

------------------------------------------------------------------------

## Technologies

-   Java 17
-   Spring Boot 3
-   Maven (with Maven Wrapper)
-   JDBC (PostgreSQL)
-   RESTful API (JSON)
-   GitHub

------------------------------------------------------------------------

## Architecture

The project follows a **layered architecture**:

Controller → Service → Repository → Database

### Layers:

-   **Controller** -- handles HTTP requests and responses
-   **Service** -- contains business logic
-   **Repository** -- handles database access using JDBC
-   **Model** -- domain entities
-   **DTO** -- data transfer between client and server
-   **Patterns** -- design pattern implementations
-   **Exception** -- global error handling
-   **Utils** -- reusable utility logic

This structure follows **Component Principles (REP, CCP, CRP)**.

------------------------------------------------------------------------

## Design Patterns

### Singleton Pattern

Used in: - DatabaseSingleton

Purpose: - Ensures a single shared database connection configuration -
Prevents multiple unnecessary database connections

### Factory Pattern

Used in: - AccountFactory - ComputerFactory

Purpose: - Creates subclasses of base types - Returns base types instead
of concrete implementations - Makes the system easily extensible

### Builder Pattern

Used in: - Account - Session

Purpose: - Simplifies creation of complex objects - Supports optional
fields - Improves readability

------------------------------------------------------------------------

## SOLID Principles

-   Single Responsibility Principle
-   Open/Closed Principle
-   Liskov Substitution Principle
-   Interface Segregation Principle
-   Dependency Inversion Principle

------------------------------------------------------------------------

## REST API Endpoints

### Accounts

-   GET /api/accounts
-   GET /api/accounts/{id}
-   POST /api/accounts
-   PUT /api/accounts/{id}/balance
-   DELETE /api/accounts/{id}

### Computers

-   GET /api/computers
-   GET /api/computers/{id}
-   POST /api/computers
-   PUT /api/computers/{id}/availability
-   DELETE /api/computers/{id}

### Sessions

-   GET /api/sessions
-   GET /api/sessions/{id}
-   POST /api/sessions/start
-   POST /api/sessions/{id}/end

------------------------------------------------------------------------

## Sample JSON

### Create Account

``` json
{
  "username": "john_doe",
  "email": "john@mail.com",
  "initialBalance": 5000,
  "role": "CLIENT"
}
```

------------------------------------------------------------------------

## Database Configuration

Database: PostgreSQL

Credentials: - Username: user - Password: 11

application.properties:

``` properties
spring.datasource.url=jdbc:postgresql://localhost:5432/computer_club
spring.datasource.username=user
spring.datasource.password=11
```

------------------------------------------------------------------------

## Database Schema

accounts: - id (PK) - username - email - balance - role

computers: - id (PK) - name - type - available - price_per_hour

sessions: - id (PK) - account_id (FK) - computer_id (FK) - start_time -
end_time - total_cost

------------------------------------------------------------------------

## How to Run

``` bash
git clone https://github.com/your-username/computer-club-management-api
cd computer-club-management-api
./mvnw clean install
./mvnw spring-boot:run
```

Application URL: http://localhost:8080

------------------------------------------------------------------------

## UML Diagram

See docs/uml.png

------------------------------------------------------------------------

## Reflection

During this project, I learned how to design a real-world backend system
using Spring Boot and REST principles. The most challenging part was
converting a console-based application into a RESTful API while keeping
clean architecture.

Implementing design patterns helped me understand their real purpose,
not just theory. Using Maven and GitHub improved project organization
and reproducibility.

This project significantly improved my understanding of backend
development and professional Java architecture.

------------------------------------------------------------------------

## Author

Dauren Alaukhan
