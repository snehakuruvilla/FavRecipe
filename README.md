# 🍲 Recipe Management API

A production-ready RESTful API built for managing favorite recipes, specifically designed as a technical assessment for ABN AMRO. This project demonstrates modern Spring Boot practices, high test coverage, and containerized infrastructure.

---

## 🏗 Key Architectural Features

- **Dynamic Querying:** Implemented using **JPA Specifications** to allow complex, multi-parameter filtering (e.g., "Find vegetarian recipes that include potatoes but exclude salmon").
- **Concurrency Control:** Utilizes **Optimistic Locking** (`@Version`) to prevent "lost update" scenarios in multi-user environments.
- **Resilience:** Global exception handling via `@RestControllerAdvice` ensures standardized, safe error responses.
- **Validation:** Strict input validation using JSR-303 (Hibernate Validator) to ensure data integrity.

---

## 🚀 Getting Started

### 1. Prerequisites
- **JDK 21**
- **Docker & Docker Compose**
- **Maven 3.9+**

### 2. Start the Infrastructure
The application requires a PostgreSQL database. A pre-configured `docker-compose.yml` is provided.

```bash
docker-compose down -d
docker-compose up -d

# Clean, test, and package
mvn clean install

# Run the application
mvn spring-boot:run

The application will be available at: http://localhost:8080/swagger-ui/index.html