# User Orchestration API

A comprehensive Spring Boot backend application that loads user data from an external API into an H2 database and provides RESTful endpoints for user management.

## 🚀 Features

- **Spring Boot 3.2.0** with Java 17
- **H2 In-Memory Database** with console access
- **RESTful API** with comprehensive endpoints
- **Swagger/OpenAPI 3** documentation
- **External API Integration** with retry mechanism
- **Comprehensive Testing** with JUnit 5 and Mockito
- **Docker Support** with multi-stage build
- **Code Coverage** with JaCoCo
- **Global Exception Handling**
- **Request/Response Validation**
- **Structured Logging**
- **Health Checks** with Spring Actuator

## 🛠 Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database**
- **Spring WebFlux** (for external API calls)
- **Springdoc OpenAPI 3**
- **Maven**
- **JUnit 5 & Mockito**
- **JaCoCo** (Code Coverage)
- **Docker & Docker Compose**

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker (optional)

## 🚀 Quick Start

### Option 1: Using Maven

1. **Clone and navigate to the project:**
   ```bash
   cd user-orchestration-api
   ```

2. **Build the application:**
   ```bash
   mvn clean package
   ```

3. **Run the application:**
   ```bash
   java -jar target/user-orchestration-api-1.0.0.jar
   ```

### Option 2: Using Docker

1. **Build and run with Docker Compose:**
   ```bash
   docker-compose up --build
   ```

2. **Or build and run manually:**
   ```bash
   docker build -t user-orchestration-api .
   docker run -p 8080:8080 user-orchestration-api
   ```

### Option 3: Using the provided script

```bash
chmod +x run.sh
./run.sh
```

## 📚 API Documentation

### Swagger UI
- **URL:** http://localhost:8080/api/swagger-ui.html
- **Description:** Interactive API documentation with testing capabilities

### OpenAPI Specification
- **URL:** http://localhost:8080/api/api-docs
- **Description:** Raw OpenAPI 3.0 specification in JSON format

## 🗄️ Database Access

### H2 Console
- **URL:** http://localhost:8080/h2-console
- **JDBC URL:** `jdbc:h2:mem:userdb`
- **Username:** `sa`
- **Password:** `password`

## 🔌 API Endpoints

### Base URL: `http://localhost:8080/api`

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/users/load` | Load users from external API |
| `GET` | `/users` | Get all users |
| `GET` | `/users/{id}` | Get user by ID |
| `GET` | `/users/email/{email}` | Get user by email |
| `GET` | `/users/external/{externalId}` | Get user by external ID |
| `GET` | `/users/search?q={searchTerm}` | Search users by free text |
| `GET` | `/users/count` | Get total user count |

### Example API Calls

```bash
# Load users from external API
curl -X POST http://localhost:8080/api/users/load

# Get all users
curl http://localhost:8080/api/users

# Get user by ID
curl http://localhost:8080/api/users/1

# Get user by email
curl http://localhost:8080/api/users/email/john.doe@example.com

# Search users
curl "http://localhost:8080/api/users/search?q=John"

# Get user count
curl http://localhost:8080/api/users/count
```

## 🏗️ Project Structure

```
src/
├── main/
│   ├── java/com/quizme/
│   │   ├── UserOrchestrationApplication.java
│   │   ├── config/
│   │   │   └── WebClientConfig.java
│   │   ├── controller/
│   │   │   └── UserController.java
│   │   ├── dto/
│   │   │   ├── ApiResponse.java
│   │   │   └── ExternalUserResponse.java
│   │   ├── exception/
│   │   │   ├── ExternalApiException.java
│   │   │   ├── GlobalExceptionHandler.java
│   │   │   └── UserNotFoundException.java
│   │   ├── model/
│   │   │   ├── User.java
│   │   │   ├── Address.java
│   │   │   ├── Bank.java
│   │   │   ├── Company.java
│   │   │   ├── Coordinates.java
│   │   │   └── Hair.java
│   │   ├── repository/
│   │   │   └── UserRepository.java
│   │   └── service/
│   │       ├── ExternalApiService.java
│   │       └── UserService.java
│   └── resources/
│       └── application.yml
└── test/
    └── java/com/quizme/
        ├── UserOrchestrationApplicationTests.java
        ├── controller/
        │   └── UserControllerTest.java
        └── service/
            └── UserServiceTest.java
```

## ⚙️ Configuration

### Application Properties (`application.yml`)

```yaml
# Server Configuration
server:
  port: 8080
  servlet:
    context-path: /api

# H2 Database
spring:
  datasource:
    url: jdbc:h2:mem:userdb
    username: sa
    password: password
  h2:
    console:
      enabled: true
      path: /h2-console

# External API Configuration
external:
  api:
    users:
      url: https://dummyjson.com/users
      timeout: 5000
      retry:
        max-attempts: 3
        backoff:
          initial-interval: 1000
          multiplier: 2.0
          max-interval: 10000

# Swagger Configuration
springdoc:
  api-docs:
    path: /api-docs
  swagger-ui:
    path: /swagger-ui.html
```

## 🧪 Testing

### Run Tests
```bash
# Run all tests
mvn test

# Run tests with coverage
mvn clean test jacoco:report

# Run specific test class
mvn test -Dtest=UserServiceTest

# Run specific test method
mvn test -Dtest=UserServiceTest#getUserById_Success
```

### Test Coverage
- **Location:** `target/site/jacoco/index.html`
- **Command:** `mvn clean test jacoco:report`

## 🔍 Monitoring & Health Checks

### Actuator Endpoints
- **Health Check:** http://localhost:8080/api/actuator/health
- **Info:** http://localhost:8080/api/actuator/info
- **Metrics:** http://localhost:8080/api/actuator/metrics

## 🐳 Docker

### Build Image
```bash
docker build -t user-orchestration-api .
```

### Run Container
```bash
docker run -p 8080:8080 user-orchestration-api
```

### Docker Compose
```bash
# Start services
docker-compose up

# Start in background
docker-compose up -d

# Stop services
docker-compose down
```

## 📊 Code Quality

### Code Coverage
- **JaCoCo** integration for code coverage reporting
- **Coverage Report:** `target/site/jacoco/index.html`

### Code Practices Implemented
- ✅ **Modular Design** - Layered architecture (Controller → Service → Repository)
- ✅ **Comprehensive Logging** - Structured logging with different levels
- ✅ **Exception Handling** - Global exception handler with custom exceptions
- ✅ **Input Validation** - Request validation and error handling
- ✅ **Unit Testing** - Comprehensive test coverage with Mockito
- ✅ **Integration Testing** - Controller and service layer tests
- ✅ **Externalized Configuration** - YAML-based configuration
- ✅ **Performance Optimization** - Connection pooling, caching, and efficient queries
- ✅ **Security** - Input sanitization and validation
- ✅ **Monitoring** - Health checks and metrics with Spring Actuator

## 🚀 Deployment

### Production Considerations
1. **Database:** Replace H2 with PostgreSQL/MySQL for production
2. **Security:** Add authentication and authorization
3. **Logging:** Configure external logging (ELK stack)
4. **Monitoring:** Add application monitoring (Prometheus/Grafana)
5. **Caching:** Implement Redis for caching
6. **Load Balancing:** Use multiple instances behind a load balancer

### Environment Variables
```bash
# Database
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/userdb
SPRING_DATASOURCE_USERNAME=user
SPRING_DATASOURCE_PASSWORD=password

# External API
EXTERNAL_API_USERS_URL=https://api.example.com/users
EXTERNAL_API_TIMEOUT=10000

# Server
SERVER_PORT=8080
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Support

For support and questions:
- **Email:** support@quizme.com
- **Documentation:** Check the Swagger UI at http://localhost:8080/api/swagger-ui.html

## 🎯 Quick Links

- **Swagger UI:** http://localhost:8080/api/swagger-ui.html
- **H2 Console:** http://localhost:8080/h2-console
- **Health Check:** http://localhost:8080/api/actuator/health
- **API Docs:** http://localhost:8080/api/api-docs

---

**Happy Coding! 🚀**



