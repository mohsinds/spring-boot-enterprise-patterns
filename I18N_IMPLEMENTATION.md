# Internationalization (i18n) Implementation Guide

## Overview

This project implements comprehensive internationalization (i18n) support following Spring Boot best practices. All user-facing messages, error messages, and validation messages are externalized to resource files with multi-language support.

> **📖 Related Documentation:**
> - **[Main README](./README.md)** - Project overview and quick start
> - **[Design Patterns Complete Guide](./DESIGN_PATTERNS_COMPLETE.md)** - Design patterns implementation
> - **[Design Patterns README](./DESIGN_PATTERNS_README.md)** - Quick pattern reference
> - **[Multi-Tenant Platform Guide](./MULTI_TENANT_PLATFORM_README.md)** - Enterprise platform implementation

## Architecture

### Components

1. **Message Resource Files** (`src/main/resources/`)
   - `messages.properties` - Default messages (English)
   - `messages_en.properties` - Explicit English messages
   - `messages_es.properties` - Spanish messages
   - Easy to add more languages (e.g., `messages_fr.properties` for French)

2. **MessageService** (`infrastructure/MessageService.java`)
   - Centralized service for accessing internationalized messages
   - Automatic locale resolution from `LocaleContextHolder`
   - Support for parameterized messages
   - Fallback handling

3. **MessageSourceConfig** (`config/MessageSourceConfig.java`)
   - Configures `MessageSource` bean
   - Sets up `LocaleResolver` (AcceptHeaderLocaleResolver)
   - Configures `LocaleChangeInterceptor` for manual locale switching

4. **WebConfig** (`config/WebConfig.java`)
   - Registers `LocaleChangeInterceptor` in the interceptor chain

## How It Works

### 1. Automatic Locale Detection

The application automatically detects the user's preferred language from the HTTP `Accept-Language` header:

```http
GET /api/patterns/strategy/health
Accept-Language: es
```

This will return Spanish messages.

### 2. Manual Locale Switching

You can also change the locale using a query parameter:

```http
GET /api/patterns/strategy/health?lang=es
GET /api/patterns/strategy/health?lang=en
```

### 3. Using MessageService in Code

```java
@Service
@RequiredArgsConstructor
public class MyService {
    private final MessageService messageService;
    
    public void doSomething() {
        // Simple message
        String message = messageService.getMessage("error.validation.failed");
        
        // Parameterized message
        String message = messageService.getMessage("payment.processing.failed", errorMessage);
        
        // With default value
        String message = messageService.getMessageOrDefault("some.key", "Default value");
    }
}
```

### 4. Validation Messages

Validation messages in DTOs use message keys:

```java
@NotBlank(message = "{validation.payment.method.required}")
private String paymentMethod;
```

Spring automatically resolves these using the configured `MessageSource`.

## Message Key Naming Convention

Messages are organized by category with dot notation:

- `error.*` - Error messages
- `validation.*` - Validation messages
- `payment.*` - Payment-related messages
- `command.*` - Command pattern messages
- `pattern.demo.*` - Pattern demonstration messages
- `pattern.test.*` - Pattern test messages
- `api.*` - API documentation messages
- `schema.*` - Schema description messages
- `log.*` - Logging messages

## Adding a New Language

1. Create a new properties file: `messages_<locale>.properties`
   - Example: `messages_fr.properties` for French
   - Example: `messages_de.properties` for German

2. Copy all keys from `messages.properties` and translate the values

3. Add the locale to `MessageSourceConfig.java`:

```java
List<Locale> supportedLocales = Arrays.asList(
    Locale.ENGLISH,
    new Locale("es"),
    new Locale("fr"),  // Add French
    Locale.getDefault()
);
```

4. Restart the application

## Best Practices Applied

✅ **Centralized Message Management** - All messages in resource files  
✅ **UTF-8 Encoding** - Proper character support for all languages  
✅ **Fallback Mechanism** - Falls back to default locale if message not found  
✅ **Parameterized Messages** - Support for dynamic content  
✅ **Automatic Locale Detection** - From HTTP headers  
✅ **Manual Locale Override** - Via query parameter  
✅ **Type-Safe Access** - Through MessageService  
✅ **Validation Integration** - Bean Validation uses message keys  
✅ **Exception Handling** - Global exception handler uses message keys  

## Testing i18n

### Using curl

```bash
# English (default)
curl http://localhost:8080/api/patterns/strategy/health

# Spanish
curl -H "Accept-Language: es" http://localhost:8080/api/patterns/strategy/health

# Spanish via query parameter
curl http://localhost:8080/api/patterns/strategy/health?lang=es
```

### Using HTTP Files

```http
### English
GET http://localhost:8080/api/patterns/strategy/health

### Spanish (via header)
GET http://localhost:8080/api/patterns/strategy/health
Accept-Language: es

### Spanish (via query parameter)
GET http://localhost:8080/api/patterns/strategy/health?lang=es
```

## Current Language Support

- ✅ **English (en)** - Default
- ✅ **Spanish (es)** - Complete translation

## Files Modified

1. **Resource Files**
   - `src/main/resources/messages.properties`
   - `src/main/resources/messages_en.properties`
   - `src/main/resources/messages_es.properties`

2. **Configuration**
   - `src/main/resources/application.properties` - i18n configuration
   - `src/main/java/.../config/MessageSourceConfig.java` - MessageSource setup
   - `src/main/java/.../config/WebConfig.java` - Locale interceptor registration

3. **Infrastructure**
   - `src/main/java/.../infrastructure/MessageService.java` - Message access service

4. **Updated Components**
   - `GlobalExceptionHandler` - Uses MessageService
   - `PaymentController` - Uses MessageService
   - `PaymentRequest` - Validation messages use keys

## Next Steps

To complete i18n implementation across all layers:

1. Update remaining controllers to use MessageService
2. Update service layer messages
3. Update command pattern messages
4. Add more languages as needed
5. Consider adding locale to response headers

## Related Documentation

- **[Main README](./README.md)** - Project overview and navigation
- **[Design Patterns Complete Guide](./DESIGN_PATTERNS_COMPLETE.md)** - Design patterns with i18n examples
- **[Design Patterns README](./DESIGN_PATTERNS_README.md)** - Quick pattern reference
- **[Multi-Tenant Platform Guide](./MULTI_TENANT_PLATFORM_README.md)** - Platform using i18n for error messages

## Usage in Multi-Tenant Platform

The Multi-Tenant Order & Audit Platform uses i18n for:
- Error messages (tenant not found, user disabled, etc.)
- Validation messages (order items, SKU, quantity, price)
- All user-facing error responses

See [Multi-Tenant Platform Guide](./MULTI_TENANT_PLATFORM_README.md) for implementation details.

---

**Author:** Enterprise Design Patterns Team  
**Last Updated:** 2026-01-21
