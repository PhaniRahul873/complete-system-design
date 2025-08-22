package com.quizme.service;

import com.quizme.dto.ApiResponse;
import com.quizme.dto.ExternalUserResponse;
import com.quizme.exception.ExternalApiException;
import com.quizme.exception.UserNotFoundException;
import com.quizme.model.User;
import com.quizme.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Unit tests for UserService
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    
    @Mock
    private UserRepository userRepository;
    
    @Mock
    private ExternalApiService externalApiService;
    
    @InjectMocks
    private UserService userService;
    
    private User testUser1;
    private User testUser2;
    private List<User> testUsers;
    
    @BeforeEach
    void setUp() {
        testUser1 = new User();
        testUser1.setId(1L);
        testUser1.setExternalId(1);
        testUser1.setFirstName("John");
        testUser1.setLastName("Doe");
        testUser1.setSsn("123-45-6789");
        testUser1.setEmail("john.doe@example.com");
        
        testUser2 = new User();
        testUser2.setId(2L);
        testUser2.setExternalId(2);
        testUser2.setFirstName("Jane");
        testUser2.setLastName("Smith");
        testUser2.setSsn("987-65-4321");
        testUser2.setEmail("jane.smith@example.com");
        
        testUsers = Arrays.asList(testUser1, testUser2);
    }
    
    @Test
    void loadUsersFromExternalApi_Success() {
        // Given
        ExternalUserResponse externalResponse = new ExternalUserResponse();
        externalResponse.setUsers(testUsers);
        externalResponse.setTotal(2);
        
        when(externalApiService.testApiConnectivity()).thenReturn(true);
        when(externalApiService.fetchUsers()).thenReturn(externalResponse);
        when(userRepository.saveAll(any())).thenReturn(testUsers);
        
        // When
        ApiResponse<Integer> response = userService.loadUsersFromExternalApi();
        
        // Then
        assertNotNull(response);
        assertEquals("SUCCESS", response.getStatus());
        assertEquals(2, response.getData());
        verify(userRepository).deleteAll();
        verify(userRepository).saveAll(testUsers);
    }
    
    @Test
    void loadUsersFromExternalApi_ApiNotAccessible() {
        // Given
        when(externalApiService.testApiConnectivity()).thenReturn(false);
        
        // When & Then
        assertThrows(ExternalApiException.class, () -> {
            userService.loadUsersFromExternalApi();
        });
        
        verify(userRepository, never()).deleteAll();
        verify(userRepository, never()).saveAll(any());
    }
    
    @Test
    void loadUsersFromExternalApi_NoUsersReceived() {
        // Given
        ExternalUserResponse externalResponse = new ExternalUserResponse();
        externalResponse.setUsers(null);
        
        when(externalApiService.testApiConnectivity()).thenReturn(true);
        when(externalApiService.fetchUsers()).thenReturn(externalResponse);
        
        // When
        ApiResponse<Integer> response = userService.loadUsersFromExternalApi();
        
        // Then
        assertNotNull(response);
        assertEquals("SUCCESS", response.getStatus());
        assertEquals(0, response.getData());
        verify(userRepository, never()).deleteAll();
        verify(userRepository, never()).saveAll(any());
    }
    
    @Test
    void getAllUsers_Success() {
        // Given
        when(userRepository.findAll()).thenReturn(testUsers);
        
        // When
        List<User> result = userService.getAllUsers();
        
        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(userRepository).findAll();
    }
    
    @Test
    void getUserById_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser1));
        
        // When
        User result = userService.getUserById(1L);
        
        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("John", result.getFirstName());
        verify(userRepository).findById(1L);
    }
    
    @Test
    void getUserById_NotFound() {
        // Given
        when(userRepository.findById(999L)).thenReturn(Optional.empty());
        
        // When & Then
        assertThrows(UserNotFoundException.class, () -> {
            userService.getUserById(999L);
        });
        
        verify(userRepository).findById(999L);
    }
    
    @Test
    void getUserByEmail_Success() {
        // Given
        when(userRepository.findByEmail("john.doe@example.com")).thenReturn(Optional.of(testUser1));
        
        // When
        User result = userService.getUserByEmail("john.doe@example.com");
        
        // Then
        assertNotNull(result);
        assertEquals("john.doe@example.com", result.getEmail());
        verify(userRepository).findByEmail("john.doe@example.com");
    }
    
    @Test
    void getUserByEmail_NotFound() {
        // Given
        when(userRepository.findByEmail("nonexistent@example.com")).thenReturn(Optional.empty());
        
        // When & Then
        assertThrows(UserNotFoundException.class, () -> {
            userService.getUserByEmail("nonexistent@example.com");
        });
        
        verify(userRepository).findByEmail("nonexistent@example.com");
    }
    
    @Test
    void getUserByExternalId_Success() {
        // Given
        when(userRepository.findByExternalId(1)).thenReturn(Optional.of(testUser1));
        
        // When
        User result = userService.getUserByExternalId(1);
        
        // Then
        assertNotNull(result);
        assertEquals(1, result.getExternalId());
        verify(userRepository).findByExternalId(1);
    }
    
    @Test
    void getUserByExternalId_NotFound() {
        // Given
        when(userRepository.findByExternalId(999)).thenReturn(Optional.empty());
        
        // When & Then
        assertThrows(UserNotFoundException.class, () -> {
            userService.getUserByExternalId(999);
        });
        
        verify(userRepository).findByExternalId(999);
    }
    
    @Test
    void searchUsersByFreeText_Success() {
        // Given
        when(userRepository.findByFreeTextSearch("John")).thenReturn(Arrays.asList(testUser1));
        
        // When
        List<User> result = userService.searchUsersByFreeText("John");
        
        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getFirstName());
        verify(userRepository).findByFreeTextSearch("John");
    }
    
    @Test
    void searchUsersByFreeText_EmptySearchTerm() {
        // When
        List<User> result = userService.searchUsersByFreeText("");
        
        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(userRepository, never()).findByFreeTextSearch(anyString());
    }
    
    @Test
    void searchUsersByFreeText_NullSearchTerm() {
        // When
        List<User> result = userService.searchUsersByFreeText(null);
        
        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(userRepository, never()).findByFreeTextSearch(anyString());
    }
    
    @Test
    void getUserCount_Success() {
        // Given
        when(userRepository.count()).thenReturn(2L);
        
        // When
        long result = userService.getUserCount();
        
        // Then
        assertEquals(2L, result);
        verify(userRepository).count();
    }
    
    @Test
    void userExistsByEmail_Success() {
        // Given
        when(userRepository.existsByEmail("john.doe@example.com")).thenReturn(true);
        
        // When
        boolean result = userService.userExistsByEmail("john.doe@example.com");
        
        // Then
        assertTrue(result);
        verify(userRepository).existsByEmail("john.doe@example.com");
    }
    
    @Test
    void userExistsBySsn_Success() {
        // Given
        when(userRepository.existsBySsn("123-45-6789")).thenReturn(true);
        
        // When
        boolean result = userService.userExistsBySsn("123-45-6789");
        
        // Then
        assertTrue(result);
        verify(userRepository).existsBySsn("123-45-6789");
    }
}