# Download Instructions for User Orchestration API

## 🎯 Quick Download & Run

### Step 1: Download the Project
You can download this project as a ZIP file or clone it from the repository.

### Step 2: Extract and Navigate
```bash
# If you downloaded a ZIP file
unzip user-orchestration-api.zip
cd user-orchestration-api

# If you cloned from git
git clone <repository-url>
cd user-orchestration-api
```

### Step 3: Run the Application

#### Option A: Using the provided script (Recommended)
```bash
chmod +x run.sh
./run.sh
```

#### Option B: Using Maven
```bash
mvn clean package
java -jar target/user-orchestration-api-1.0.0.jar
```

#### Option C: Using Docker
```bash
docker-compose up --build
```

### Step 4: Access the Application

Once the application is running, you can access:

- **🌐 Swagger UI (API Documentation):** http://localhost:8080/api/swagger-ui.html
- **🗄️ H2 Database Console:** http://localhost:8080/h2-console
- **📊 Health Check:** http://localhost:8080/api/actuator/health
- **📋 API Documentation:** http://localhost:8080/api/api-docs

### Step 5: Test the API

```bash
# Test if the application is running
curl http://localhost:8080/api/users/count

# Load users from external API
curl -X POST http://localhost:8080/api/users/load

# Get all users
curl http://localhost:8080/api/users
```

## 🔧 Prerequisites

Make sure you have:
- **Java 17** or higher installed
- **Maven 3.6+** installed (for Maven option)
- **Docker** installed (for Docker option)

## 📚 What's Included

This download includes:
- ✅ Complete Spring Boot application
- ✅ H2 in-memory database
- ✅ Swagger API documentation
- ✅ Comprehensive test suite
- ✅ Docker configuration
- ✅ Maven build configuration
- ✅ Detailed README with examples

## 🚀 Features Available

- **RESTful API** with 7 endpoints
- **External API integration** with retry mechanism
- **Free text search** functionality
- **Database console** for direct data access
- **Interactive API documentation** with Swagger UI
- **Health monitoring** with Spring Actuator
- **Comprehensive error handling**
- **Unit and integration tests**

## 🆘 Need Help?

- Check the main [README.md](README.md) for detailed documentation
- Access the Swagger UI for interactive API testing
- Review the test files for usage examples
- Check the application logs for debugging information

---

**Enjoy exploring the User Orchestration API! 🎉**