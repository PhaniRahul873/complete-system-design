package com.quizme.controller;

import com.quizme.dto.ApiResponse;
import com.quizme.exception.ExternalApiException;
import com.quizme.exception.UserNotFoundException;
import com.quizme.model.User;
import com.quizme.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for User operations
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@RestController
@RequestMapping("/users")
@Validated
@Tag(name = "User Management", description = "APIs for managing user data")
public class UserController {
    
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    
    private final UserService userService;
    
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    /**
     * Load all users from external API into the database
     * 
     * @return ResponseEntity with the number of users loaded
     */
    @PostMapping("/load")
    @Operation(
            summary = "Load users from external API",
            description = "Fetches user data from https://dummyjson.com/users and loads it into the H2 database"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Users loaded successfully",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error or external API failure")
    })
    public ResponseEntity<ApiResponse<Integer>> loadUsersFromExternalApi() {
        logger.info("Received request to load users from external API");
        
        try {
            ApiResponse<Integer> response = userService.loadUsersFromExternalApi();
            logger.info("Successfully loaded users from external API: {}", response.getData());
            return ResponseEntity.ok(response);
        } catch (ExternalApiException e) {
            logger.error("External API error: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(ApiResponse.error("Failed to load users from external API", e.getMessage()));
        } catch (Exception e) {
            logger.error("Unexpected error loading users: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Internal server error", e.getMessage()));
        }
    }
    
    /**
     * Get all users from the database
     * 
     * @return ResponseEntity with list of all users
     */
    @GetMapping
    @Operation(
            summary = "Get all users",
            description = "Retrieves all users from the H2 database"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Users retrieved successfully",
                    content = @Content(schema = @Schema(implementation = User.class))),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ApiResponse<List<User>>> getAllUsers() {
        logger.debug("Received request to get all users");
        
        try {
            List<User> users = userService.getAllUsers();
            logger.debug("Retrieved {} users from database", users.size());
            return ResponseEntity.ok(ApiResponse.success("Users retrieved successfully", users));
        } catch (Exception e) {
            logger.error("Error retrieving users: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve users", e.getMessage()));
        }
    }
    
    /**
     * Get user by ID
     * 
     * @param id the user ID
     * @return ResponseEntity with the user
     */
    @GetMapping("/{id}")
    @Operation(
            summary = "Get user by ID",
            description = "Retrieves a specific user by their database ID"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User found",
                    content = @Content(schema = @Schema(implementation = User.class))),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "User not found"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ApiResponse<User>> getUserById(
            @Parameter(description = "User ID", required = true)
            @PathVariable @NotNull Long id) {
        logger.debug("Received request to get user by ID: {}", id);
        
        try {
            User user = userService.getUserById(id);
            logger.debug("Found user with ID: {}", id);
            return ResponseEntity.ok(ApiResponse.success("User found", user));
        } catch (UserNotFoundException e) {
            logger.warn("User not found with ID: {}", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User not found", e.getMessage()));
        } catch (Exception e) {
            logger.error("Error retrieving user by ID {}: {}", id, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve user", e.getMessage()));
        }
    }
    
    /**
     * Get user by email
     * 
     * @param email the email address
     * @return ResponseEntity with the user
     */
    @GetMapping("/email/{email}")
    @Operation(
            summary = "Get user by email",
            description = "Retrieves a specific user by their email address"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User found",
                    content = @Content(schema = @Schema(implementation = User.class))),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "User not found"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid email format"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ApiResponse<User>> getUserByEmail(
            @Parameter(description = "Email address", required = true)
            @PathVariable @Email @NotBlank String email) {
        logger.debug("Received request to get user by email: {}", email);
        
        try {
            User user = userService.getUserByEmail(email);
            logger.debug("Found user with email: {}", email);
            return ResponseEntity.ok(ApiResponse.success("User found", user));
        } catch (UserNotFoundException e) {
            logger.warn("User not found with email: {}", email);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User not found", e.getMessage()));
        } catch (Exception e) {
            logger.error("Error retrieving user by email {}: {}", email, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve user", e.getMessage()));
        }
    }
    
    /**
     * Get user by external ID
     * 
     * @param externalId the external ID
     * @return ResponseEntity with the user
     */
    @GetMapping("/external/{externalId}")
    @Operation(
            summary = "Get user by external ID",
            description = "Retrieves a specific user by their external ID from the original API"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User found",
                    content = @Content(schema = @Schema(implementation = User.class))),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "User not found"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ApiResponse<User>> getUserByExternalId(
            @Parameter(description = "External ID", required = true)
            @PathVariable @NotNull Integer externalId) {
        logger.debug("Received request to get user by external ID: {}", externalId);
        
        try {
            User user = userService.getUserByExternalId(externalId);
            logger.debug("Found user with external ID: {}", externalId);
            return ResponseEntity.ok(ApiResponse.success("User found", user));
        } catch (UserNotFoundException e) {
            logger.warn("User not found with external ID: {}", externalId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User not found", e.getMessage()));
        } catch (Exception e) {
            logger.error("Error retrieving user by external ID {}: {}", externalId, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve user", e.getMessage()));
        }
    }
    
    /**
     * Search users by free text on firstName, lastName, and ssn
     * 
     * @param searchTerm the search term
     * @return ResponseEntity with list of matching users
     */
    @GetMapping("/search")
    @Operation(
            summary = "Search users by free text",
            description = "Searches users by free text on firstName, lastName, and ssn fields"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Search completed successfully",
                    content = @Content(schema = @Schema(implementation = User.class))),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid search term"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ApiResponse<List<User>>> searchUsersByFreeText(
            @Parameter(description = "Search term for firstName, lastName, or ssn", required = true)
            @RequestParam @NotBlank String searchTerm) {
        logger.debug("Received request to search users with term: {}", searchTerm);
        
        try {
            List<User> users = userService.searchUsersByFreeText(searchTerm);
            logger.debug("Found {} users matching search term: {}", users.size(), searchTerm);
            return ResponseEntity.ok(ApiResponse.success(
                    String.format("Found %d users matching search criteria", users.size()),
                    users
            ));
        } catch (Exception e) {
            logger.error("Error searching users with term {}: {}", searchTerm, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to search users", e.getMessage()));
        }
    }
    
    /**
     * Get user count
     * 
     * @return ResponseEntity with the total number of users
     */
    @GetMapping("/count")
    @Operation(
            summary = "Get user count",
            description = "Returns the total number of users in the database"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Count retrieved successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ApiResponse<Long>> getUserCount() {
        logger.debug("Received request to get user count");
        
        try {
            long count = userService.getUserCount();
            logger.debug("Total users in database: {}", count);
            return ResponseEntity.ok(ApiResponse.success("User count retrieved successfully", count));
        } catch (Exception e) {
            logger.error("Error getting user count: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to get user count", e.getMessage()));
        }
    }
}