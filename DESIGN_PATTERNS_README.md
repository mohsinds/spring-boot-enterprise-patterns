# Design Patterns Playground - Architecture & Quick Reference

> **📚 For detailed pattern explanations, use cases, and learning resources, see [DESIGN_PATTERNS_COMPLETE.md](./DESIGN_PATTERNS_COMPLETE.md)**

A comprehensive Spring Boot application demonstrating **16 design patterns** with enterprise-grade implementations following SOLID principles and Java best practices.

> **📖 Related Documentation:**
> - **[Main README](./README.md)** - Project overview and quick start
> - **[Design Patterns Complete Guide](./DESIGN_PATTERNS_COMPLETE.md)** - Detailed pattern explanations
> - **[Multi-Tenant Platform Guide](./MULTI_TENANT_PLATFORM_README.md)** - Enterprise platform using these patterns
> - **[I18N Implementation Guide](./I18N_IMPLEMENTATION.md)** - Internationalization setup

## Features

✅ **16 Design Patterns Implemented**
- Singleton
- Factory Method
- Abstract Factory
- Builder
- Adapter
- Command
- Decorator
- Strategy (Enhanced)
- Observer
- Facade
- Repository
- Mediator
- State
- Prototype
- Chain of Responsibility
- Strategy Advanced

✅ **Enterprise Best Practices**
- Global Exception Handling (`@ControllerAdvice`)
- Request Logging Interceptors
- Metrics Integration (Micrometer/Prometheus)
- Comprehensive Logging
- DTO Pattern
- Dependency Injection
- SOLID Principles throughout

## 🏗️ Architecture

This project follows **industry best practices** with clear separation of concerns:

```
src/main/java/com/mohsindev/springbootenterprisepatterns/
├── controller/              # REST Controllers (organized by pattern)
│   ├── abstractfactory/    # Abstract Factory controller
│   ├── adapter/            # Adapter controller
│   ├── builder/            # Builder controller
│   ├── command/            # Command controller
│   ├── decorator/          # Decorator controller
│   ├── facade/            # Facade controller
│   ├── factorymethod/      # Factory Method controller
│   ├── mediator/           # Mediator controller
│   ├── observer/           # Observer controller
│   ├── prototype/          # Prototype controller
│   ├── repository/         # Repository controller
│   ├── singleton/          # Singleton controller
│   ├── state/              # State controller
│   ├── chainofresponsibility/ # Chain of Responsibility controller
│   └── PaymentController.java # Strategy pattern controller
├── services/                # Pattern implementations
│   ├── abstractfactory/     # Contracts, implementations, scenarios
│   ├── adapter/
│   ├── builder/
│   ├── command/
│   ├── decorator/
│   ├── facade/
│   ├── factorymethod/
│   ├── mediator/
│   ├── observer/
│   ├── prototype/
│   ├── repository/
│   ├── singleton/
│   ├── state/
│   └── chainofresponsibility/
├── dto/                     # Data Transfer Objects
│   ├── abstractfactory/     # Pattern-specific DTOs
│   ├── chainofresponsibility/
│   ├── command/
│   └── factorymethod/
├── domain/                  # Domain models and shared DTOs
│   ├── dto/                 # Shared DTOs (PatternDemoResponse, etc.)
│   └── model/               # Domain models (Order, Account, Money, Quote, etc.)
├── service/                 # Business services
│   └── strategy/            # Strategy pattern implementation
├── config/                  # Configuration classes (CORS, WebConfig)
├── exception/               # Exception handling (@ControllerAdvice)
├── infrastructure/          # Cross-cutting concerns (Metrics)
└── interceptor/             # Request interceptors (Logging)
```

**Key Architectural Decisions:**
- **Layered Architecture**: Clear separation between controllers, services, and domain
- **Pattern Organization**: Each pattern has its own package under `services/` and `controller/`
- **DTO Separation**: Pattern-specific DTOs in `dto/<pattern>/`, shared DTOs in `domain/dto/`
- **SOLID Principles**: Applied throughout the codebase

## API Endpoints

### Pattern Demonstration Endpoints

Each pattern has two endpoints:
- `GET /api/patterns/{pattern-name}/demo` - Demonstrates the pattern
- `GET /api/patterns/{pattern-name}/test` - Runs pattern tests

**Available Patterns:**
- `/api/patterns/singleton`
- `/api/patterns/factory-method`
- `/api/patterns/abstract-factory`
- `/api/patterns/builder`
- `/api/patterns/adapter`
- `/api/patterns/command`
- `/api/patterns/decorator`
- `/api/patterns/strategy`
- `/api/patterns/observer`
- `/api/patterns/facade`
- `/api/patterns/repository`
- `/api/patterns/mediator`
- `/api/patterns/state`
- `/api/patterns/prototype`
- `/api/patterns/chain-of-responsibility`

## SOLID Principles Applied

### Single Responsibility Principle (SRP)
- Each class has one clear responsibility
- Controllers handle HTTP requests only
- Services handle business logic only
- Repositories handle data access only

### Open/Closed Principle (OCP)
- Patterns are open for extension (new strategies, validators, etc.)
- Closed for modification (core interfaces unchanged)

### Liskov Substitution Principle (LSP)
- All implementations are interchangeable
- Strategy implementations can be swapped

### Interface Segregation Principle (ISP)
- Focused, minimal interfaces
- Clients depend only on what they need

### Dependency Inversion Principle (DIP)
- High-level modules depend on abstractions
- Dependency injection throughout
- Spring's IoC container manages dependencies

## Enterprise Features

### Global Exception Handling
- `@ControllerAdvice` handles all exceptions
- Consistent error response format
- Proper HTTP status codes

### Request Interceptors
- Request/response logging
- Correlation ID tracking
- Execution time measurement

### Metrics Integration
- Micrometer metrics
- Pattern execution tracking
- Prometheus-compatible endpoints

### Logging
- Structured logging with SLF4J
- Request correlation IDs
- Pattern execution logging

## Running the Application

```bash
mvn spring-boot:run
```

Access:
- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html` (if configured)

## 🧪 Testing the API

### Using HTTP Files

The project includes ready-to-use HTTP request files:
- **[requests/patterns.http](./requests/patterns.http)** - All pattern endpoints with examples
- **[requests/requests.http](./requests/requests.http)** - Legacy payment endpoints

### Using Swagger UI

1. Start the application: `./mvnw spring-boot:run`
2. Navigate to: `http://localhost:8080/swagger-ui.html`
3. Explore endpoints with **pre-filled request body examples**
4. Try requests directly from the browser - no need to write JSON manually!

### Example Usage

```bash
# Singleton Pattern
curl http://localhost:8080/api/patterns/singleton/demo

# Factory Method Pattern
curl http://localhost:8080/api/patterns/factory-method/demo

# Strategy Pattern - Credit Card
curl -X POST http://localhost:8080/api/patterns/strategy/process \
  -H "Content-Type: application/json" \
  -d '{
    "paymentMethod": "CREDIT_CARD",
    "amount": 100.50,
    "cardNumber": "4111111111111111",
    "cardHolderName": "John Doe",
    "expiryDate": "12/28",
    "cvv": "123"
  }'

# Strategy Pattern - PayPal
curl -X POST http://localhost:8080/api/patterns/strategy/process \
  -H "Content-Type: application/json" \
  -d '{
    "paymentMethod": "PAYPAL",
    "amount": 50.00,
    "email": "user@example.com"
  }'
```

**💡 Tip**: Use Swagger UI for easier testing - request bodies are pre-filled with examples!

## Design Pattern Details

Each pattern implementation includes:
- Clear interface/abstraction
- Multiple concrete implementations
- Proper dependency injection
- Unit testable design
- Documentation and comments
- Enterprise considerations (thread-safety, scalability)

## Best Practices Demonstrated

1. **Dependency Injection** - All dependencies injected via constructor
2. **Interface-Based Design** - Programs to interfaces, not implementations
3. **Separation of Concerns** - Clear boundaries between layers
4. **Error Handling** - Comprehensive exception handling
5. **Logging** - Proper logging at appropriate levels
6. **Metrics** - Observable system with metrics
7. **Validation** - Input validation using Bean Validation
8. **Documentation** - Comprehensive JavaDoc comments

## 📚 Learning Resources

- **[DESIGN_PATTERNS_COMPLETE.md](./DESIGN_PATTERNS_COMPLETE.md)** - Comprehensive learning guide with pattern explanations, when to use/not use, and examples
- **[README.md](./README.md)** - Project overview and quick start guide
- **[requests/patterns.http](./requests/patterns.http)** - All API endpoints ready to test

## 🎓 Learning Path

1. **Start Here**: Read [README.md](./README.md) for project overview
2. **Learn Patterns**: Study [DESIGN_PATTERNS_COMPLETE.md](./DESIGN_PATTERNS_COMPLETE.md) for detailed explanations
3. **Practice**: Use Swagger UI or HTTP files to test patterns
4. **Explore Code**: Study the implementation in `src/main/java/`
5. **Apply**: Use patterns in your own projects

## 🔗 Quick Links

- **Swagger UI**: `http://localhost:8080/swagger-ui.html` (when app is running)
- **API Docs**: `http://localhost:8080/v3/api-docs`
- **Complete Guide**: [DESIGN_PATTERNS_COMPLETE.md](./DESIGN_PATTERNS_COMPLETE.md)
- **Main README**: [README.md](./README.md)
- **Multi-Tenant Platform**: [MULTI_TENANT_PLATFORM_README.md](./MULTI_TENANT_PLATFORM_README.md)
- **I18N Guide**: [I18N_IMPLEMENTATION.md](./I18N_IMPLEMENTATION.md)

## 🏢 Design Patterns in Production

Many patterns demonstrated here are used in the [Multi-Tenant Order & Audit Platform](./MULTI_TENANT_PLATFORM_README.md):

- **Repository Pattern** - MySQL and MongoDB data access
- **Ports & Adapters** - Hexagonal architecture
- **Strategy Pattern** - Extensible pricing strategies
- **Command Pattern** - Order operations
- **Observer Pattern** - Audit event publishing
- **Facade Pattern** - Order orchestration
- **Chain of Responsibility** - Validation pipeline

---

**This is a learning/teaching repository demonstrating enterprise Spring Boot patterns and practices.**
