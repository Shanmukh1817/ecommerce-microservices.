# E-Commerce Microservices

A backend system for a simple e-commerce platform, built with **Java 17**,
**Spring Boot 3**, and **Spring Cloud** (Netflix Eureka + Spring Cloud
Gateway + OpenFeign).

## Architecture

```
                        ┌────────────────┐
                        │  Eureka Server │  (port 8761)
                        │ Service Registry│
                        └───────┬────────┘
                                │ services register here
              ┌─────────────────┼─────────────────┐
              │                 │                  │
      ┌───────▼──────┐  ┌───────▼────────┐ ┌───────▼────────┐
      │  API Gateway │  │ Product Service│ │  Order Service │
      │  (port 8080) │  │  (port 8081)   │ │  (port 8082)   │
      └───────┬──────┘  └────────────────┘ └────────┬───────┘
              │                                       │
     client requests                          Feign HTTP call
     /api/products/**  ─────────────────────►  (via Eureka lookup)
     /api/orders/**    ─────────────────────►  Product Service
```

- **Eureka Server** — service registry. Every other service registers
  itself here on startup so others can find it by name instead of a
  hardcoded host/port.
- **API Gateway** — single entry point for clients. Routes
  `/api/products/**` to `product-service` and `/api/orders/**` to
  `order-service`.
- **Product Service** — owns product data. Full CRUD REST API backed
  by Spring Data JPA + H2 in-memory database.
- **Order Service** — owns order data. When you place an order, it
  calls Product Service over HTTP (via a declarative Feign client) to
  check price/stock and reduce inventory, then saves the order in its
  own database.

Each service has its **own database** — this is deliberate. In a real
microservices system, services never share a database or reach into
another service's tables directly; they only talk over the network via
well-defined APIs. That's the main architectural point this project
demonstrates.

## Tech stack

| Concern              | Technology                          |
|-----------------------|--------------------------------------|
| Language / runtime    | Java 17                             |
| Framework              | Spring Boot 3.2                     |
| Service discovery      | Netflix Eureka (Spring Cloud)       |
| API Gateway             | Spring Cloud Gateway                |
| Inter-service calls    | OpenFeign (declarative HTTP client) |
| Persistence             | Spring Data JPA + H2 (in-memory)    |
| Validation               | Jakarta Bean Validation             |
| Build tool                | Maven (multi-module)                |

## Running locally

Start each service **in this order** (each in its own terminal):

```bash
cd eureka-server   && mvn spring-boot:run   # 1. registry first
cd api-gateway     && mvn spring-boot:run   # 2.
cd product-service && mvn spring-boot:run   # 3.
cd order-service   && mvn spring-boot:run   # 4.
```

Check the Eureka dashboard at `http://localhost:8761` — you should see
all three services registered within ~30 seconds.

Alternatively, run everything with Docker:
```bash
docker-compose up --build
```

## Example requests (through the gateway, port 8080)

```bash
# Create a product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Wireless Mouse","description":"Ergonomic","price":25.99,"quantity":100}'

# List products
curl http://localhost:8080/api/products

# Place an order (productId=1, quantity=2)
curl -X POST "http://localhost:8080/api/orders?productId=1&quantity=2"

# Get the order
curl http://localhost:8080/api/orders/1
```

Placing an order triggers order-service → (Feign) → product-service to
verify stock, calculate the total price, and decrement inventory —
then order-service persists the order in its own database.

## Project structure

```
ecommerce-microservices/
├── eureka-server/     # service discovery
├── api-gateway/        # routing / single entry point
├── product-service/    # product CRUD
├── order-service/       # order placement, calls product-service
└── docker-compose.yml
```
