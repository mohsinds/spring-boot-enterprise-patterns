# Configuration Guide

This project uses Spring Boot profile-based configuration with YAML files for managing different environments.

## Configuration Files

The project uses the following configuration files:

- ✅ **`application-example.yml`** - Template file (committed to git, safe to share)
- ❌ **`application.yml`** - Base configuration (gitignored, create from example)
- ❌ **`application-dev.yml`** - Development profile configuration (gitignored, create from example)
- ❌ **`application-prod.yml`** - Production profile configuration (gitignored, create from example)

**Important:** Only `application-example.yml` is committed to git. All other configuration files are in `.gitignore` to prevent committing credentials.

## First Time Setup

See [SETUP.md](SETUP.md) for instructions on creating your configuration files from the example.

## Profile Activation

### Development Profile (Default)

The `dev` profile is the default and is automatically activated if no profile is specified.

**Features:**
- Shows SQL queries in logs
- Uses local database connections
- Debug logging enabled
- Auto-creates MongoDB indexes

**To run with dev profile:**
```bash
# Default (no need to specify)
./mvnw spring-boot:run

# Or explicitly
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Production Profile

The `prod` profile is used for production deployments.

**Features:**
- No SQL logging
- Requires all environment variables to be set
- Connection pooling optimized
- Production-grade logging
- SSL enabled for database connections

**To run with prod profile:**
```bash
# Set environment variables first
export DB_HOST=your-db-host
export DB_PORT=3306
export DB_NAME=order_platform
export DB_USER=your_db_user
export DB_PASSWORD=your_secure_password
export MONGODB_URI=mongodb://your-mongo-host:27017/order_platform

# Then run with prod profile
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

Or set the profile via environment variable:
```bash
export SPRING_PROFILES_ACTIVE=prod
./mvnw spring-boot:run
```

## Environment Variables

All sensitive values should be provided via environment variables. The YAML files use placeholders like `${DB_PASSWORD}` which are resolved from environment variables.

### Required Environment Variables

#### For Development (with defaults):
- `DB_HOST` (default: `127.0.0.1`)
- `DB_PORT` (default: `3306`)
- `DB_NAME` (default: `order_platform`)
- `DB_USER` (default: `root`)
- `DB_PASSWORD` (no default - **must be set**)
- `MONGODB_URI` (default: `mongodb://localhost:27017/order_platform`)

#### For Production (all required):
- `DB_HOST` - Database hostname
- `DB_PORT` - Database port (default: 3306)
- `DB_NAME` - Database name
- `DB_USER` - Database username
- `DB_PASSWORD` - Database password (**REQUIRED**)
- `MONGODB_URI` - MongoDB connection string (**REQUIRED**)

### Setting Environment Variables

#### Linux/macOS:
```bash
export DB_PASSWORD=your_password
export MONGODB_URI=mongodb://localhost:27017/order_platform
```

#### Windows (PowerShell):
```powershell
$env:DB_PASSWORD="your_password"
$env:MONGODB_URI="mongodb://localhost:27017/order_platform"
```

#### Windows (CMD):
```cmd
set DB_PASSWORD=your_password
set MONGODB_URI=mongodb://localhost:27017/order_platform
```

#### Using .env file (optional):
You can also create a `.env` file in the project root (not committed to git) and source it:
```bash
# Linux/macOS
source .env

# Or use a tool like direnv
```

## Configuration Priority

Spring Boot resolves configuration in this order (highest to lowest priority):

1. **Command-line arguments** - `--spring.datasource.password=mypass`
2. **Environment variables** - `DB_PASSWORD=mypass`
3. **Profile-specific YAML** - `application-prod.yml`
4. **Base YAML** - `application.yml`
5. **Default values** in YAML files

## Local Development Setup

1. **Copy example configuration:**
   ```bash
   # The application-dev.yml already has sensible defaults
   # Just make sure environment variables are set
   ```

2. **Set your database password:**
   ```bash
   export DB_PASSWORD=your_mysql_password
   ```

3. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```

   Or with Maven:
   ```bash
   ./mvnw clean spring-boot:run
   ```

## Production Deployment

1. **Set all required environment variables** on your production server:
   ```bash
   export SPRING_PROFILES_ACTIVE=prod
   export DB_HOST=production-db-host
   export DB_PORT=3306
   export DB_NAME=order_platform_prod
   export DB_USER=prod_user
   export DB_PASSWORD=secure_production_password
   export MONGODB_URI=mongodb://prod-mongo-host:27017/order_platform
   ```

2. **Build the application:**
   ```bash
   ./mvnw clean package
   ```

3. **Run with production profile:**
   ```bash
   java -jar target/spring-boot-enterprise-patterns-0.0.1-SNAPSHOT.jar
   ```

   Or explicitly:
   ```bash
   java -jar -Dspring.profiles.active=prod target/spring-boot-enterprise-patterns-0.0.1-SNAPSHOT.jar
   ```

## Docker Deployment

If deploying with Docker, pass environment variables:

```dockerfile
FROM openjdk:17-jdk-slim
COPY target/spring-boot-enterprise-patterns-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=prod", "app.jar"]
```

```bash
docker run -e SPRING_PROFILES_ACTIVE=prod \
  -e DB_HOST=db-host \
  -e DB_PASSWORD=secure_password \
  -e MONGODB_URI=mongodb://mongo-host:27017/order_platform \
  spring-boot-enterprise-patterns
```

## Security Best Practices

✅ **DO:**
- Use environment variables for all sensitive values
- Keep `application-prod.yml` in version control with placeholder values
- Use different credentials for each environment
- Rotate passwords regularly
- Use secrets management tools in production (AWS Secrets Manager, HashiCorp Vault, etc.)

❌ **DON'T:**
- Commit real passwords or API keys to version control
- Use the same credentials across environments
- Hardcode sensitive values in YAML files
- Share production credentials

## Troubleshooting

### Application can't connect to database

1. **Check active profile:**
   ```bash
   # Look for this in startup logs:
   # The following profiles are active: dev
   ```

2. **Verify environment variables are set:**
   ```bash
   echo $DB_PASSWORD
   echo $MONGODB_URI
   ```

3. **Check configuration is loaded:**
   - Enable debug logging: `logging.level.org.springframework.boot.context.config=DEBUG`
   - Check startup logs for configuration resolution

4. **Verify database is running:**
   ```bash
   # MySQL
   mysql -h 127.0.0.1 -u root -p
   
   # MongoDB
   mongosh mongodb://localhost:27017
   ```

### Profile not activating

- Check `SPRING_PROFILES_ACTIVE` environment variable
- Verify profile name matches exactly (case-sensitive)
- Check for typos in profile activation flags

## Additional Resources

- [Spring Boot Externalized Configuration](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.external-config)
- [Spring Profiles](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.profiles)
