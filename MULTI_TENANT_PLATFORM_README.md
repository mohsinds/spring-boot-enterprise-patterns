# Multi-Tenant Order & Audit Platform

Enterprise-grade Spring Boot 3 application implementing a multi-tenant order management system with comprehensive audit logging.

> **📖 Related Documentation:**
> - **[Main README](./README.md)** - Project overview and quick start
> - **[Design Patterns Complete Guide](./DESIGN_PATTERNS_COMPLETE.md)** - Learn the patterns used here
> - **[Design Patterns README](./DESIGN_PATTERNS_README.md)** - Quick pattern reference
> - **[I18N Implementation Guide](./I18N_IMPLEMENTATION.md)** - Internationalization setup

## Architecture Overview

This platform follows **Hexagonal Architecture (Ports & Adapters)** with clear SOLID principles:

### Technology Stack
- **Java 17** with **Spring Boot 3.3.1**
- **MySQL** (System of Record) - JPA/Hibernate
- **MongoDB** (High-Volume Document Store) - Spring Data MongoDB
- **OAuth2 + JWT** - Spring Authorization Server
- **Flyway** - Database Migrations
- **Maven** - Build Tool

### Architecture Layers

```
┌─────────────────────────────────────────────────────────┐
│                    Controllers                          │
│              (HTTP/REST Endpoints)                      │
└────────────────────┬──────────────────────────────────┘
                     │
┌────────────────────▼──────────────────────────────────┐
│              Application Layer                         │
│         (Use Cases / Orchestration)                   │
│  - OrderService                                       │
│  - AuditService                                       │
└────────────────────┬──────────────────────────────────┘
                     │
┌────────────────────▼──────────────────────────────────┐
│              Domain Layer                              │
│  ┌──────────────┐  ┌──────────────┐                  │
│  │   Entities   │  │    Ports      │                  │
│  │  (MySQL)     │  │ (Interfaces)  │                  │
│  └──────────────┘  └──────────────┘                  │
│  ┌──────────────┐                                     │
│  │  Documents   │                                     │
│  │  (MongoDB)   │                                     │
│  └──────────────┘                                     │
└────────────────────┬──────────────────────────────────┘
                     │
┌────────────────────▼──────────────────────────────────┐
│              Adapters Layer                            │
│  ┌──────────────┐  ┌──────────────┐                  │
│  │   MySQL      │  │   MongoDB     │                  │
│  │  (JPA)       │  │  (Spring Data)│                  │
│  └──────────────┘  └──────────────┘                  │
│  ┌──────────────┐                                     │
│  │  Security    │                                     │
│  │  (JWT)       │                                     │
│  └──────────────┘                                     │
└────────────────────────────────────────────────────────┘
```

## Data Model

### MySQL (System of Record)

#### Tables
- **tenants** - Multi-tenant organizations
- **users** - System users (tenant-scoped)
- **roles** - User roles (ROLE_ADMIN, ROLE_USER)
- **user_roles** - User-role mapping
- **orders** - Order headers
- **order_items** - Order line items

### MongoDB (Document Store)

#### Collections
- **audit_events** - Audit trail for all entity changes
- **auth_events** - Authentication/login events
- **order_snapshots** - Versioned order state snapshots

## Security & Multi-Tenancy

### OAuth2 + JWT Flow

1. **Authorization Server** (port 8080) issues JWT tokens
2. **Resource Server** validates JWT tokens
3. **Tenant Isolation** enforced via JWT `tenant_id` claim
4. **Scope-based Authorization**: `orders:read`, `orders:write`

### JWT Claims
- `tenant_id` - Tenant identifier (enforced for all requests)
- `sub` - User ID
- `scope` - OAuth2 scopes
- `roles` - User roles

### Tenant Enforcement Rules
- ✅ Tenant ID extracted from JWT claim only
- ✅ All repository queries filtered by tenantId
- ❌ Tenant ID never accepted from request body/query params

## API Endpoints

### Orders

| Method | Endpoint | Description | Scope Required |
|--------|----------|-------------|----------------|
| POST | `/api/v1/orders` | Create order | `orders:write` |
| PUT | `/api/v1/orders/{id}` | Update order | `orders:write` |
| GET | `/api/v1/orders/{id}` | Get order | `orders:read` |
| GET | `/api/v1/orders` | Search orders | `orders:read` |
| GET | `/api/v1/orders/{id}/snapshots` | Get snapshots | `orders:read` |

### Audit

| Method | Endpoint | Description | Scope Required |
|--------|----------|-------------|----------------|
| GET | `/api/v1/audit` | Get audit trail | `orders:read` |
| GET | `/api/v1/auth/events` | Get auth events | `orders:read` |

## Configuration

### Environment Variables

Create a `.env` file or set environment variables:

```bash
# MySQL Configuration
DB_HOST=127.0.0.1
DB_PORT=3306
DB_NAME=order_platform
DB_USER=root
DB_PASSWORD=final1947!

# MongoDB Configuration
MONGODB_URI=mongodb://localhost:27071/order_platform
```

### Application Properties

The application uses environment variable substitution. Defaults are provided in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://${DB_HOST:127.0.0.1}:${DB_PORT:3306}/${DB_NAME:order_platform}?...
spring.datasource.username=${DB_USER:root}
spring.datasource.password=${DB_PASSWORD:}
spring.data.mongodb.uri=${MONGODB_URI:mongodb://localhost:27071/order_platform}
```

## Setup & Running

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8.0+ (running on 127.0.0.1:3306)
- MongoDB (running on localhost:27071)

### Database Setup

1. **MySQL**: Flyway will automatically create schema on startup
2. **MongoDB**: Collections and indexes created automatically

### Running the Application

```bash
# Set environment variables (or use .env file)
export DB_HOST=127.0.0.1
export DB_USER=root
export DB_PASSWORD=final1947!
export MONGODB_URI=mongodb://localhost:27071/order_platform

# Run application
mvn spring-boot:run
```

### Getting an OAuth2 Token

1. **Authorization Code Flow** (Browser):
   ```
   http://localhost:8080/oauth2/authorize?client_id=order-client&response_type=code&scope=orders:read orders:write&redirect_uri=http://127.0.0.1:8080/login/oauth2/code/order-client
   ```

2. **Client Credentials** (for testing):
   Use Spring Authorization Server's token endpoint with client credentials.

### Example API Request

```bash
# Create Order
curl -X POST http://localhost:8080/api/v1/orders \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "items": [
      {
        "sku": "SKU001",
        "quantity": 2,
        "price": 10.50
      }
    ]
  }'
```

## Design Patterns Used

This platform implements several design patterns demonstrated in the [Design Patterns Playground](./DESIGN_PATTERNS_COMPLETE.md):

1. **Repository Pattern** - Abstraction over data persistence (MySQL & MongoDB)
2. **Ports & Adapters (Hexagonal)** - Clean architecture boundaries
3. **Strategy Pattern** - Pricing, tax, discount strategies (extensible)
4. **Command Pattern** - Order operations (undoable)
5. **Observer Pattern** - Domain events → audit logging
6. **Facade Pattern** - Simplified order orchestration
7. **Chain of Responsibility** - Validation pipeline

**📖 Learn More**: See [Design Patterns Complete Guide](./DESIGN_PATTERNS_COMPLETE.md) for detailed pattern explanations and examples.

## Testing

### Unit Tests

```bash
mvn test
```

Tests cover:
- OrderService business logic
- JWT token claims extraction
- Tenant isolation enforcement
- Repository adapters

### Integration Tests

See `requests/orders.http` for manual API testing examples.

## Production Considerations

### Security
- ✅ JWT token validation
- ✅ Tenant isolation enforced
- ✅ Scope-based authorization
- ✅ Password hashing (BCrypt)
- ⚠️ **TODO**: Implement proper user authentication (currently uses in-memory user)
- ⚠️ **TODO**: Add rate limiting
- ⚠️ **TODO**: Add CORS configuration for production

### Performance
- ✅ Database indexes (MySQL + MongoDB)
- ✅ Connection pooling (HikariCP)
- ✅ MongoDB compound indexes for queries
- ⚠️ **TODO**: Add caching layer (Redis)
- ⚠️ **TODO**: Implement outbox pattern for audit events (currently dual-write)

### Monitoring
- ✅ Actuator endpoints (`/actuator/health`, `/actuator/metrics`)
- ✅ Prometheus metrics
- ✅ Correlation ID tracking
- ✅ Structured logging

## Project Structure

```
src/main/java/com/mohsindev/springbootenterprisepatterns/
├── application/          # Use cases / orchestration
│   ├── OrderService.java
│   ├── AuditService.java
│   └── CorrelationIdService.java
├── controller/          # REST controllers
│   ├── OrderController.java
│   ├── AuditController.java
│   └── AuthController.java
├── domain/              # Domain layer
│   ├── model/           # Entities & Documents
│   └── ports/           # Port interfaces
├── adapters/            # Adapter implementations
│   ├── persistence/
│   │   ├── mysql/       # JPA repositories
│   │   └── mongo/       # MongoDB repositories
│   └── security/        # JWT claim extraction
├── dto/                 # Data Transfer Objects
│   ├── order/
│   └── audit/
├── config/              # Configuration classes
│   ├── SecurityConfig.java
│   ├── AuthorizationServerConfig.java
│   └── MongoIndexConfig.java
└── infrastructure/     # Cross-cutting concerns
    ├── MessageService.java
    └── MetricsService.java

src/main/resources/
├── db/migration/        # Flyway migrations
└── messages*.properties # i18n messages
```

## Related Documentation

- **[Main README](./README.md)** - Project overview and navigation
- **[Design Patterns Complete Guide](./DESIGN_PATTERNS_COMPLETE.md)** - Learn the patterns used in this platform
- **[Design Patterns README](./DESIGN_PATTERNS_README.md)** - Quick pattern reference
- **[I18N Implementation Guide](./I18N_IMPLEMENTATION.md)** - Internationalization details
- **[API Requests](./requests/orders.http)** - Ready-to-use API testing examples

## License

This is a demonstration project for enterprise architecture patterns.
