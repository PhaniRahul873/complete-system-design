package com.quizme.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.quizme.dto.ApiResponse;
import com.quizme.exception.ExternalApiException;
import com.quizme.exception.UserNotFoundException;
import com.quizme.model.User;
import com.quizme.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for UserController
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@WebMvcTest(UserController.class)
class UserControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private UserService userService;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    private User testUser;
    
    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setExternalId(1);
        testUser.setFirstName("John");
        testUser.setLastName("Doe");
        testUser.setEmail("john.doe@example.com");
    }
    
    @Test
    void loadUsersFromExternalApi_Success() throws Exception {
        ApiResponse<Integer> response = ApiResponse.success("Successfully loaded 2 users from external API", 2);
        when(userService.loadUsersFromExternalApi()).thenReturn(response);

        mockMvc.perform(post("/api/users/load")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.message").value("Successfully loaded 2 users from external API"))
                .andExpect(jsonPath("$.data").value(2));

        verify(userService).loadUsersFromExternalApi();
    }
    
    @Test
    void loadUsersFromExternalApi_ExternalApiError() throws Exception {
        when(userService.loadUsersFromExternalApi())
                .thenThrow(new ExternalApiException("External API is not accessible"));

        mockMvc.perform(post("/api/users/load")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.status").value("error"))
                .andExpect(jsonPath("$.message").value("External API is not accessible"));

        verify(userService).loadUsersFromExternalApi();
    }
    
    @Test
    void getAllUsers_Success() throws Exception {
        List<User> users = Arrays.asList(testUser);
        when(userService.getAllUsers()).thenReturn(users);

        mockMvc.perform(get("/api/users")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0].id").value(1))
                .andExpect(jsonPath("$.data[0].firstName").value("John"));

        verify(userService).getAllUsers();
    }
    
    @Test
    void getUserById_Success() throws Exception {
        when(userService.getUserById(1L)).thenReturn(testUser);

        mockMvc.perform(get("/api/users/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.firstName").value("John"));

        verify(userService).getUserById(1L);
    }
    
    @Test
    void getUserById_NotFound() throws Exception {
        when(userService.getUserById(999L))
                .thenThrow(new UserNotFoundException("User not found with ID: 999"));

        mockMvc.perform(get("/api/users/999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value("error"))
                .andExpect(jsonPath("$.message").value("User not found with ID: 999"));

        verify(userService).getUserById(999L);
    }
    
    @Test
    void getUserByEmail_Success() throws Exception {
        when(userService.getUserByEmail("john.doe@example.com")).thenReturn(testUser);

        mockMvc.perform(get("/api/users/email/john.doe@example.com")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.data.email").value("john.doe@example.com"));

        verify(userService).getUserByEmail("john.doe@example.com");
    }
    
    @Test
    void getUserByEmail_NotFound() throws Exception {
        when(userService.getUserByEmail("nonexistent@example.com"))
                .thenThrow(new UserNotFoundException("User not found with email: nonexistent@example.com"));

        mockMvc.perform(get("/api/users/email/nonexistent@example.com")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value("error"))
                .andExpect(jsonPath("$.message").value("User not found with email: nonexistent@example.com"));

        verify(userService).getUserByEmail("nonexistent@example.com");
    }
    
    @Test
    void getUserByEmail_InvalidEmail() throws Exception {
        mockMvc.perform(get("/api/users/email/invalid-email")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("error"))
                .andExpect(jsonPath("$.message").value("Invalid email format"));
    }
    
    @Test
    void getUserByExternalId_Success() throws Exception {
        when(userService.getUserByExternalId(1)).thenReturn(testUser);

        mockMvc.perform(get("/api/users/external/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.data.externalId").value(1));

        verify(userService).getUserByExternalId(1);
    }
    
    @Test
    void getUserByExternalId_NotFound() throws Exception {
        when(userService.getUserByExternalId(999))
                .thenThrow(new UserNotFoundException("User not found with external ID: 999"));

        mockMvc.perform(get("/api/users/external/999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value("error"))
                .andExpect(jsonPath("$.message").value("User not found with external ID: 999"));

        verify(userService).getUserByExternalId(999);
    }
    
    @Test
    void searchUsersByFreeText_Success() throws Exception {
        List<User> users = Arrays.asList(testUser);
        when(userService.searchUsersByFreeText("John")).thenReturn(users);

        mockMvc.perform(get("/api/users/search")
                .param("q", "John")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0].firstName").value("John"));

        verify(userService).searchUsersByFreeText("John");
    }
    
    @Test
    void searchUsersByFreeText_MissingSearchTerm() throws Exception {
        mockMvc.perform(get("/api/users/search")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("error"))
                .andExpect(jsonPath("$.message").value("Search term is required"));
    }
    
    @Test
    void searchUsersByFreeText_EmptySearchTerm() throws Exception {
        mockMvc.perform(get("/api/users/search")
                .param("q", "")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("error"))
                .andExpect(jsonPath("$.message").value("Search term cannot be empty"));
    }
    
    @Test
    void getUserCount_Success() throws Exception {
        when(userService.getUserCount()).thenReturn(5L);

        mockMvc.perform(get("/api/users/count")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.data").value(5));

        verify(userService).getUserCount();
    }
}