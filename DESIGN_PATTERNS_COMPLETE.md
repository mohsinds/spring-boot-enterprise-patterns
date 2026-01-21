# Design Patterns Implementation - Complete Learning Guide

## 📚 Overview

This Spring Boot application demonstrates **16 design patterns** with enterprise-grade implementations following SOLID principles, best practices, and comprehensive documentation.

**Purpose**: This guide serves as both a **reference implementation** and a **learning resource** for understanding design patterns in a real-world context.

> **📖 Related Documentation:**
> - **[Main README](./README.md)** - Project overview and quick start
> - **[Design Patterns README](./DESIGN_PATTERNS_README.md)** - Quick reference and architecture
> - **[Multi-Tenant Platform Guide](./MULTI_TENANT_PLATFORM_README.md)** - Enterprise platform implementation
> - **[I18N Implementation Guide](./I18N_IMPLEMENTATION.md)** - Internationalization setup

## 🎓 How to Use This Guide

1. **For Learning**: Read each pattern section to understand the concept, when to use it, and see a real implementation
2. **For Reference**: Use the endpoint table to quickly find and test patterns
3. **For Practice**: Run the demos and tests to see patterns in action
4. **For Implementation**: Study the code structure and apply similar patterns in your projects

## 📖 Pattern Categories

Design patterns are categorized into three main groups:

- **Creational Patterns**: Deal with object creation mechanisms
- **Structural Patterns**: Deal with object composition and relationships
- **Behavioral Patterns**: Deal with object interaction and responsibility distribution

## All Patterns Implemented

### 1. Singleton Pattern (Creational)

**What is it?**  
Ensures a class has only one instance and provides a global point of access to it.

**When to Use:**
- ✅ Need exactly one instance of a class (database connections, configuration, logging)
- ✅ Global access point required
- ✅ Expensive object creation that should be shared
- ✅ Control access to shared resource

**When NOT to Use:**
- ❌ When multiple instances are needed
- ❌ When you need lazy initialization with complex dependencies
- ❌ In multi-threaded environments without proper synchronization (use Spring's singleton scope instead)

**Route:** `/api/patterns/singleton`

**Use Case:** Configuration Service
- Single instance manages global configuration
- Thread-safe implementation using Spring's singleton scope
- Shared state management

**Endpoints:**
- `GET /api/patterns/singleton/demo` - Demonstrates singleton behavior
- `GET /api/patterns/singleton/test` - Runs singleton tests

**Implementation:**
- `ConfigurationService` interface
- `ConfigurationServiceImpl` with thread-safe counters
- Spring singleton scope management (Spring handles thread-safety)

**Key Learning Points:**
- Spring's `@Service` and `@Component` annotations create singleton beans by default
- Thread-safety is crucial in singleton implementations
- Consider using Spring's IoC container instead of manual singleton implementation

---

### 2. Factory Method Pattern (Creational)

**What is it?**  
Provides an interface for creating objects, but lets subclasses decide which class to instantiate. Factory Method lets a class defer instantiation to subclasses.

**When to Use:**
- ✅ Don't know beforehand the exact types and dependencies of objects your code will work with
- ✅ Want to provide a library of products and only reveal their interfaces, not implementations
- ✅ Want to extend your internal component factory
- ✅ Need to decouple object creation from object usage

**When NOT to Use:**
- ❌ When you can use a simple constructor
- ❌ When the creation logic is straightforward and doesn't need abstraction

**Route:** `/api/patterns/factory-method`

**Use Case:** Order Validator Factory
- Creates different validators based on order characteristics
- Standard vs. Large order validators
- Dynamic validator selection

**Endpoints:**
- `GET /api/patterns/factory-method/demo`
- `GET /api/patterns/factory-method/test`

**Implementation:**
- `OrderValidatorFactory` interface
- `StandardOrderValidator` and `LargeOrderValidator`
- Factory selects validator based on order size

**Key Learning Points:**
- Factory Method promotes loose coupling by removing the need to bind application-specific classes into your code
- The pattern makes code more flexible and easier to extend
- Spring's `@Bean` methods are examples of Factory Method pattern

---

### 3. Abstract Factory Pattern (Creational)

**What is it?**  
Provides an interface for creating families of related or dependent objects without specifying their concrete classes.

**When to Use:**
- ✅ Need to create families of related products
- ✅ Want to ensure products from one family are used together
- ✅ Need to provide a library of products and only reveal their interfaces
- ✅ Want to configure an application with one of multiple families of products

**When NOT to Use:**
- ❌ When products in a family are not related
- ❌ When you only need to create one type of object (use Factory Method instead)

**Route:** `/api/patterns/abstract-factory`

**Use Case:** Payment Gateway Factory Families
- Creates families of related objects (gateway + configuration)
- Stripe and PayPal factory implementations
- Ensures compatible gateway-configuration pairs

**Endpoints:**
- `GET /api/patterns/abstract-factory/demo`
- `GET /api/patterns/abstract-factory/test`

**Implementation:**
- `PaymentGatewayFactory` interface
- `StripeGatewayFactory` and `PayPalGatewayFactory`
- Each factory creates gateway and its configuration

**Key Learning Points:**
- Abstract Factory is like Factory Method, but for families of products
- Ensures products from the same family are compatible
- Common in UI libraries (creating Windows/Mac/Linux UI components)

---

### 4. Builder Pattern
**Route:** `/api/patterns/builder`

**Use Case:** Order Construction
- Fluent interface for constructing complex Order objects
- Step-by-step object construction
- Immutable object creation

**Endpoints:**
- `GET /api/patterns/builder/demo`
- `GET /api/patterns/builder/test`

**Implementation:**
- `OrderBuilder` with fluent methods
- Method chaining support
- Reset capability

---

### 5. Adapter Pattern
**Route:** `/api/patterns/adapter`

**Use Case:** Legacy System Integration
- Adapts legacy market data provider to modern async interface
- Bridge between incompatible interfaces
- Legacy to modern API conversion

**Endpoints:**
- `GET /api/patterns/adapter/demo`
- `GET /api/patterns/adapter/test`

**Implementation:**
- `LegacyMarketDataProvider` interface
- `ModernMarketDataService` interface
- `LegacyToModernAdapter` implementation

---

### 6. Command Pattern
**Route:** `/api/patterns/command`

**Use Case:** Order Management with Undo/Redo
- Encapsulates requests as objects
- Undo/redo functionality
- Command history and audit trail
- Transaction rollback support

**Endpoints:**
- `GET /api/patterns/command/demo`
- `GET /api/patterns/command/test`

**Implementation:**
- `Command` interface
- `CommandInvoker` for execution and history
- `PlaceOrderCommand` and `CancelOrderCommand`
- Undo support

---

### 7. Decorator Pattern
**Route:** `/api/patterns/decorator`

**Use Case:** Cross-cutting Concerns
- Adds behavior dynamically (logging, metrics, retries)
- Composable decorators
- No core service modification

**Endpoints:**
- `GET /api/patterns/decorator/demo`
- `GET /api/patterns/decorator/test`

**Implementation:**
- `PaymentService` interface
- `BasicPaymentService` core implementation
- `LoggingPaymentServiceDecorator` and `MetricsPaymentServiceDecorator`
- Composable decorator chain

---

### 8. Strategy Pattern (Behavioral)

**What is it?**  
Defines a family of algorithms, encapsulates each one, and makes them interchangeable. Strategy lets the algorithm vary independently from clients that use it.

**When to Use:**
- ✅ Have many related classes that differ only in their behavior
- ✅ Need different variants of an algorithm
- ✅ Want to avoid exposing complex, algorithm-specific data structures to clients
- ✅ Want to avoid conditional statements for selecting algorithms

**When NOT to Use:**
- ❌ When you have only one algorithm (over-engineering)
- ❌ When algorithms are not interchangeable
- ❌ When client needs to know about strategy implementation details

**Route:** `/api/patterns/strategy`

**Use Case:** Payment Processing Strategies
- Multiple payment methods (Credit Card, PayPal, Bank Transfer)
- Runtime strategy selection
- Interchangeable algorithms

**Endpoints:**
- `POST /api/patterns/strategy/process` - Process payment (see Swagger UI for request body examples)
- `GET /api/patterns/strategy/methods` - Get available methods
- `GET /api/patterns/strategy/health` - Health check

**Implementation:**
- `PaymentStrategy` interface
- Multiple strategy implementations (`CreditCardPaymentStrategy`, `PayPalPaymentStrategy`, `BankTransferPaymentStrategy`)
- `PaymentContext` for strategy selection

**Key Learning Points:**
- Strategy pattern is one of the most commonly used patterns
- Eliminates conditional statements (if/else or switch) for algorithm selection
- Makes algorithms interchangeable and easy to test
- Spring's `ApplicationContext` uses strategy pattern for bean creation

---

### 9. Observer Pattern
**Route:** `/api/patterns/observer`

**Use Case:** Domain Events and Pub-Sub
- Event-driven architecture
- Multiple subscribers for events
- Loose coupling between components

**Endpoints:**
- `GET /api/patterns/observer/demo`
- `GET /api/patterns/observer/test`

**Implementation:**
- `EventBus` interface
- `InMemoryEventBus` implementation
- `OrderPlacedEventHandler` and `AuditEventHandler`
- Domain event publishing

---

### 10. Facade Pattern
**Route:** `/api/patterns/facade`

**Use Case:** Simplified Trading API
- Hides complexity of validation, risk, repository, events
- Simple interface for clients
- Encapsulates subsystem complexity

**Endpoints:**
- `GET /api/patterns/facade/demo`
- `GET /api/patterns/facade/test`

**Implementation:**
- `TradingServiceFacade` interface
- `TradingServiceFacadeImpl` implementation
- Delegates to mediator and repository

---

### 11. Repository Pattern
**Route:** `/api/patterns/repository`

**Use Case:** Data Access Abstraction
- Abstracts data access layer
- Easy to swap implementations
- Testable with in-memory repository

**Endpoints:**
- `GET /api/patterns/repository/demo`
- `GET /api/patterns/repository/test`

**Implementation:**
- `OrderRepository` interface
- `InMemoryOrderRepository` implementation
- CRUD operations abstraction

---

### 12. Mediator Pattern
**Route:** `/api/patterns/mediator`

**Use Case:** Order Processing Workflow
- Coordinates validation, risk check, repository, events
- Reduces coupling between components
- Centralized workflow logic

**Endpoints:**
- `GET /api/patterns/mediator/demo`
- `GET /api/patterns/mediator/test`

**Implementation:**
- `IMediator` interface
- `OrderMediator` implementation
- Coordinates multiple subsystems

---

### 13. State Pattern
**Route:** `/api/patterns/state`

**Use Case:** Order Lifecycle State Machine
- Encapsulates state-specific behavior
- Validated state transitions
- Prevents invalid operations

**Endpoints:**
- `GET /api/patterns/state/demo`
- `GET /api/patterns/state/test`

**Implementation:**
- `OrderState` interface
- `PendingState`, `PlacedState` implementations
- `OrderStateContext` for state management

---

### 14. Prototype Pattern
**Route:** `/api/patterns/prototype`

**Use Case:** Order Snapshots and Backtesting
- Deep copying of orders
- State preservation
- Template-based creation

**Endpoints:**
- `GET /api/patterns/prototype/demo`
- `GET /api/patterns/prototype/test`

**Implementation:**
- `CloneableOrder` interface
- `OrderPrototype` implementation
- Clone and snapshot methods

---

### 15. Chain of Responsibility Pattern
**Route:** `/api/patterns/chain-of-responsibility`

**Use Case:** Order Validation Pipeline
- Sequential validation steps
- Each handler processes or passes to next
- Early termination on failure

**Endpoints:**
- `GET /api/patterns/chain-of-responsibility/demo`
- `GET /api/patterns/chain-of-responsibility/test`

**Implementation:**
- `OrderValidationHandler` interface
- `BasicValidationHandler`, `AccountValidationHandler`, `RiskValidationHandler`
- `ValidationChainBuilder` for chain construction

---

### 16. Strategy Advanced (Enhanced)
**Route:** `/api/patterns/strategy` (already implemented)

**Use Case:** Dynamic Payment Provider Selection
- Runtime strategy selection
- Multiple payment providers
- Resolver/factory pattern combination

---

## SOLID Principles Applied

### Single Responsibility Principle (SRP)
- Each class has one clear responsibility
- Controllers handle HTTP requests only
- Services handle business logic only
- Repositories handle data access only

### Open/Closed Principle (OCP)
- Patterns are open for extension (new strategies, validators, etc.)
- Closed for modification (core interfaces unchanged)
- New implementations can be added without changing existing code

### Liskov Substitution Principle (LSP)
- All implementations are interchangeable
- Strategy implementations can be swapped
- State implementations follow same contract

### Interface Segregation Principle (ISP)
- Focused, minimal interfaces
- Clients depend only on what they need
- No fat interfaces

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

## Testing

Unit tests are provided for:
- Command pattern (CommandInvoker)
- Factory Method pattern (OrderValidatorFactory)
- Strategy pattern (PaymentContext)

Additional tests can be added following the same pattern.

## API Documentation

All endpoints follow RESTful conventions:
- `GET /api/patterns/{pattern-name}/demo` - Demonstrates pattern
- `GET /api/patterns/{pattern-name}/test` - Runs pattern tests

## Code Quality

- ✅ Comprehensive JavaDoc documentation
- ✅ SOLID principles throughout
- ✅ Professional code structure
- ✅ Error handling
- ✅ Logging and metrics
- ✅ Unit test coverage
- ✅ Best practices followed

## Running the Application

```bash
mvn spring-boot:run
```

Access:
- API: `http://localhost:8080`
- Pattern endpoints: `http://localhost:8080/api/patterns/{pattern-name}/demo`

## 🧪 Testing the Patterns

### Using HTTP Files

The project includes comprehensive HTTP request files in the `requests/` directory:
- **[requests/patterns.http](./requests/patterns.http)** - All pattern endpoints with examples
- **[requests/requests.http](./requests/requests.http)** - Legacy payment endpoints

### Using Swagger UI

1. Start the application: `./mvnw spring-boot:run`
2. Navigate to: `http://localhost:8080/swagger-ui.html`
3. Explore endpoints with **pre-filled request body examples**
4. Try requests directly from the browser - no need to write JSON manually!

### Example Usage

```bash
# Singleton pattern
curl http://localhost:8080/api/patterns/singleton/demo

# Factory Method pattern
curl http://localhost:8080/api/patterns/factory-method/demo

# Command pattern
curl http://localhost:8080/api/patterns/command/demo

# Strategy pattern (payment processing) - Credit Card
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

# Strategy pattern (payment processing) - PayPal
curl -X POST http://localhost:8080/api/patterns/strategy/process \
  -H "Content-Type: application/json" \
  -d '{
    "paymentMethod": "PAYPAL",
    "amount": 50.00,
    "email": "user@example.com"
  }'
```

**💡 Tip**: Use Swagger UI for easier testing - request bodies are pre-filled!

## 🏗️ Architecture

The project follows industry best practices with clear separation of concerns:

```
src/main/java/com/mohsindev/springbootenterprisepatterns/
├── controller/              # REST Controllers (organized by pattern)
│   ├── abstractfactory/
│   ├── adapter/
│   ├── builder/
│   └── [all other patterns]
├── services/                # Pattern implementations
│   ├── abstractfactory/     # Contracts, implementations, scenarios
│   ├── adapter/
│   └── [all other patterns]
├── dto/                     # Data Transfer Objects
│   ├── abstractfactory/     # Pattern-specific DTOs
│   ├── chainofresponsibility/
│   └── [pattern-specific DTOs]
├── domain/                  # Domain models and shared DTOs
│   ├── dto/                 # Shared DTOs
│   └── model/               # Domain models (Order, Account, etc.)
└── [config, exception, infrastructure, interceptor]
```

Each pattern includes:
- **Contract/Interface definitions** - Abstractions following Dependency Inversion Principle
- **Implementation classes** - Concrete implementations
- **Scenario classes** - Demo and test scenarios
- **REST Controllers** - API endpoints with Swagger documentation
- **Comprehensive documentation** - JavaDoc and learning resources

## 📚 Learning Path

### Beginner
1. Start with **Singleton** - simplest pattern
2. Learn **Factory Method** - common in Spring
3. Understand **Strategy** - most practical pattern
4. Study **Builder** - improves code readability

### Intermediate
5. Explore **Command** - undo/redo functionality
6. Learn **Observer** - event-driven architecture
7. Study **Decorator** - adding behavior dynamically
8. Understand **Adapter** - integrating legacy systems

### Advanced
9. Master **Abstract Factory** - creating families
10. Learn **State** - state machines
11. Study **Chain of Responsibility** - validation pipelines
12. Understand **Mediator** - reducing coupling
13. Explore **Facade** - simplifying complex subsystems
14. Learn **Repository** - data access abstraction
15. Study **Prototype** - object cloning

## 🎯 Key Takeaways

1. **Patterns solve common problems** - Don't force patterns where they don't fit
2. **SOLID principles guide design** - Patterns help achieve SOLID goals
3. **Context matters** - Choose patterns based on your specific needs
4. **Spring uses patterns extensively** - Understanding patterns helps understand Spring
5. **Practice makes perfect** - Implement patterns in your own projects

## 🔗 Related Resources

- **[Main README](./README.md)** - Project overview and quick start
- **[Design Patterns README](./DESIGN_PATTERNS_README.md)** - Architecture reference
- **[Multi-Tenant Platform Guide](./MULTI_TENANT_PLATFORM_README.md)** - Enterprise platform using these patterns
- **[I18N Implementation Guide](./I18N_IMPLEMENTATION.md)** - Internationalization setup
- **[HTTP Request Files](./requests/)** - Ready-to-use API requests
  - [patterns.http](./requests/patterns.http) - Design pattern endpoints
  - [orders.http](./requests/orders.http) - Multi-tenant platform endpoints
- **[Swagger UI](http://localhost:8080/swagger-ui.html)** - Interactive API documentation

## 🏢 Design Patterns in the Multi-Tenant Platform

Many of these design patterns are also used in the [Multi-Tenant Order & Audit Platform](./MULTI_TENANT_PLATFORM_README.md):

- **Repository Pattern** - Abstraction over MySQL and MongoDB persistence
- **Ports & Adapters (Hexagonal)** - Clean architecture boundaries
- **Strategy Pattern** - Pricing, tax, discount strategies (extensible)
- **Command Pattern** - Order operations (undoable)
- **Observer Pattern** - Domain events → audit logging
- **Facade Pattern** - Simplified order orchestration
- **Chain of Responsibility** - Validation pipeline

See the [Multi-Tenant Platform Guide](./MULTI_TENANT_PLATFORM_README.md) for real-world implementation examples.

---

**Author:** Enterprise Design Patterns Team  
**Version:** 2.0  
**Last Updated:** 2026-01-21