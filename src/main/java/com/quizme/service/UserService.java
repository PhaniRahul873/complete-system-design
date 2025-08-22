package com.quizme.service;

import com.quizme.dto.ApiResponse;
import com.quizme.dto.ExternalUserResponse;
import com.quizme.exception.ExternalApiException;
import com.quizme.exception.UserNotFoundException;
import com.quizme.model.User;
import com.quizme.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service class for User business operations
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@Service
@Transactional
public class UserService {
    
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    
    private final UserRepository userRepository;
    private final ExternalApiService externalApiService;
    
    @Autowired
    public UserService(UserRepository userRepository, ExternalApiService externalApiService) {
        this.userRepository = userRepository;
        this.externalApiService = externalApiService;
    }
    
    /**
     * Load all users from external API into the database
     * 
     * @return ApiResponse with the number of users loaded
     */
    public ApiResponse<Integer> loadUsersFromExternalApi() {
        logger.info("Starting to load users from external API");
        
        try {
            // Test API connectivity first
            if (!externalApiService.testApiConnectivity()) {
                logger.error("External API is not accessible");
                throw new ExternalApiException("External API is not accessible");
            }
            
            // Fetch users from external API
            ExternalUserResponse externalResponse = externalApiService.fetchUsers();
            
            if (externalResponse == null || externalResponse.getUsers() == null) {
                logger.warn("No users received from external API");
                return ApiResponse.success("No users to load", 0);
            }
            
            List<User> externalUsers = externalResponse.getUsers();
            logger.info("Received {} users from external API", externalUsers.size());
            
            // Clear existing data
            userRepository.deleteAll();
            logger.info("Cleared existing user data");
            
            // Save new users
            List<User> savedUsers = userRepository.saveAll(externalUsers);
            logger.info("Successfully saved {} users to database", savedUsers.size());
            
            return ApiResponse.success(
                    String.format("Successfully loaded %d users from external API", savedUsers.size()),
                    savedUsers.size()
            );
            
        } catch (Exception e) {
            logger.error("Error loading users from external API: {}", e.getMessage(), e);
            throw new ExternalApiException("Failed to load users from external API: " + e.getMessage(), e);
        }
    }
    
    /**
     * Get all users from the database
     * 
     * @return List of all users
     */
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        logger.debug("Fetching all users from database");
        return userRepository.findAll();
    }
    
    /**
     * Find user by ID
     * 
     * @param id the user ID
     * @return User if found
     * @throws UserNotFoundException if user not found
     */
    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        logger.debug("Fetching user by ID: {}", id);
        
        return userRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("User not found with ID: {}", id);
                    return new UserNotFoundException("User not found with ID: " + id);
                });
    }
    
    /**
     * Find user by email
     * 
     * @param email the email address
     * @return User if found
     * @throws UserNotFoundException if user not found
     */
    @Transactional(readOnly = true)
    public User getUserByEmail(String email) {
        logger.debug("Fetching user by email: {}", email);
        
        return userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    logger.warn("User not found with email: {}", email);
                    return new UserNotFoundException("User not found with email: " + email);
                });
    }
    
    /**
     * Find user by external ID
     * 
     * @param externalId the external ID
     * @return User if found
     * @throws UserNotFoundException if user not found
     */
    @Transactional(readOnly = true)
    public User getUserByExternalId(Integer externalId) {
        logger.debug("Fetching user by external ID: {}", externalId);
        
        return userRepository.findByExternalId(externalId)
                .orElseThrow(() -> {
                    logger.warn("User not found with external ID: {}", externalId);
                    return new UserNotFoundException("User not found with external ID: " + externalId);
                });
    }
    
    /**
     * Search users by free text on firstName, lastName, and ssn
     * 
     * @param searchTerm the search term
     * @return List of users matching the search criteria
     */
    @Transactional(readOnly = true)
    public List<User> searchUsersByFreeText(String searchTerm) {
        logger.debug("Searching users by free text: {}", searchTerm);
        
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            logger.warn("Search term is null or empty");
            return List.of();
        }
        
        List<User> results = userRepository.findByFreeTextSearch(searchTerm.trim());
        logger.debug("Found {} users matching search term: {}", results.size(), searchTerm);
        
        return results;
    }
    
    /**
     * Get user count in database
     * 
     * @return total number of users
     */
    @Transactional(readOnly = true)
    public long getUserCount() {
        long count = userRepository.count();
        logger.debug("Total users in database: {}", count);
        return count;
    }
    
    /**
     * Check if user exists by email
     * 
     * @param email the email address
     * @return true if user exists, false otherwise
     */
    @Transactional(readOnly = true)
    public boolean userExistsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
    
    /**
     * Check if user exists by SSN
     * 
     * @param ssn the SSN
     * @return true if user exists, false otherwise
     */
    @Transactional(readOnly = true)
    public boolean userExistsBySsn(String ssn) {
        return userRepository.existsBySsn(ssn);
    }
}