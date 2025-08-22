#!/bin/bash

echo "Starting User Orchestration API..."

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed. Please install Java 17 or higher."
    exit 1
fi

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "Error: Maven is not installed. Please install Maven 3.6 or higher."
    exit 1
fi

# Build the application
echo "Building the application..."
mvn clean install -DskipTests

if [ $? -ne 0 ]; then
    echo "Error: Build failed. Please check the error messages above."
    exit 1
fi

# Run the application
echo "Starting the application..."
mvn spring-boot:run

echo "Application started successfully!"
echo "Swagger UI: http://localhost:8080/api/swagger-ui.html"
echo "H2 Console: http://localhost:8080/api/h2-console"
echo "API Documentation: http://localhost:8080/api/api-docs"