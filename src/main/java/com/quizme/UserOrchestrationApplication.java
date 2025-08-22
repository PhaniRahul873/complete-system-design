package com.quizme;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Main Spring Boot Application class for User Orchestration API
 * 
 * This application provides REST endpoints to:
 * - Load user data from external API (https://dummyjson.com/users) into H2 database
 * - Search users by free text on firstName, lastName, and ssn
 * - Find specific users by id or email
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@SpringBootApplication
@EnableJpaRepositories
public class UserOrchestrationApplication {
    
    private static final Logger logger = LoggerFactory.getLogger(UserOrchestrationApplication.class);
    
    public static void main(String[] args) {
        logger.info("Starting User Orchestration API...");
        SpringApplication.run(UserOrchestrationApplication.class, args);
        logger.info("User Orchestration API started successfully!");
        logger.info("Swagger UI available at: http://localhost:8080/api/swagger-ui.html");
        logger.info("H2 Console available at: http://localhost:8080/api/h2-console");
        logger.info("API Documentation available at: http://localhost:8080/api/api-docs");
    }
}