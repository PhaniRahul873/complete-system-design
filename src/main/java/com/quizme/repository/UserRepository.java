package com.quizme.repository;

import com.quizme.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for User entity operations
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * Find user by external ID
     * 
     * @param externalId the external ID
     * @return Optional containing the user if found
     */
    Optional<User> findByExternalId(Integer externalId);
    
    /**
     * Find user by email
     * 
     * @param email the email address
     * @return Optional containing the user if found
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Find user by SSN
     * 
     * @param ssn the SSN
     * @return Optional containing the user if found
     */
    Optional<User> findBySsn(String ssn);
    
    /**
     * Free text search on firstName, lastName, and ssn
     * 
     * @param searchTerm the search term
     * @return List of users matching the search criteria
     */
    @Query("SELECT u FROM User u WHERE " +
           "LOWER(u.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(u.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(u.ssn) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<User> findByFreeTextSearch(@Param("searchTerm") String searchTerm);
    
    /**
     * Search users by firstName containing the search term
     * 
     * @param firstName the first name search term
     * @return List of users with matching first name
     */
    List<User> findByFirstNameContainingIgnoreCase(String firstName);
    
    /**
     * Search users by lastName containing the search term
     * 
     * @param lastName the last name search term
     * @return List of users with matching last name
     */
    List<User> findByLastNameContainingIgnoreCase(String lastName);
    
    /**
     * Search users by SSN containing the search term
     * 
     * @param ssn the SSN search term
     * @return List of users with matching SSN
     */
    List<User> findBySsnContainingIgnoreCase(String ssn);
    
    /**
     * Check if user exists by email
     * 
     * @param email the email address
     * @return true if user exists, false otherwise
     */
    boolean existsByEmail(String email);
    
    /**
     * Check if user exists by SSN
     * 
     * @param ssn the SSN
     * @return true if user exists, false otherwise
     */
    boolean existsBySsn(String ssn);
    
    /**
     * Check if user exists by external ID
     * 
     * @param externalId the external ID
     * @return true if user exists, false otherwise
     */
    boolean existsByExternalId(Integer externalId);
}