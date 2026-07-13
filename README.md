# Product Service

Spring Boot service for creating and listing products stored in MongoDB.

## Requirements

- Java 21
- Maven 3.9+
- Docker

## Run locally

Start MongoDB, then run the service:

```powershell
docker compose up -d
mvn spring-boot:run
```

The service listens on port `8080`.

## API

Create a product:

```http
POST http://localhost:8080/api/product
Content-Type: application/json

{
  "name": "iPhone 13",
  "description": "Smartphone",
  "price": "1200"
}
```

List products:

```http
GET http://localhost:8080/api/product
```

## Test

```powershell
mvn test
```

Tests use Testcontainers and require Docker to be running.
