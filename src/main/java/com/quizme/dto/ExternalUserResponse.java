package com.quizme.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.quizme.model.User;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * DTO for external API response structure
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@Schema(description = "External API Response Structure")
public class ExternalUserResponse {
    
    @Schema(description = "List of users from external API")
    @JsonProperty("users")
    private List<User> users;
    
    @Schema(description = "Total number of users")
    private Integer total;
    
    @Schema(description = "Number of users to skip")
    private Integer skip;
    
    @Schema(description = "Number of users to limit")
    private Integer limit;
    
    // Constructors
    public ExternalUserResponse() {}
    
    public ExternalUserResponse(List<User> users, Integer total, Integer skip, Integer limit) {
        this.users = users;
        this.total = total;
        this.skip = skip;
        this.limit = limit;
    }
    
    // Getters and Setters
    public List<User> getUsers() {
        return users;
    }
    
    public void setUsers(List<User> users) {
        this.users = users;
    }
    
    public Integer getTotal() {
        return total;
    }
    
    public void setTotal(Integer total) {
        this.total = total;
    }
    
    public Integer getSkip() {
        return skip;
    }
    
    public void setSkip(Integer skip) {
        this.skip = skip;
    }
    
    public Integer getLimit() {
        return limit;
    }
    
    public void setLimit(Integer limit) {
        this.limit = limit;
    }
    
    @Override
    public String toString() {
        return "ExternalUserResponse{" +
                "users=" + (users != null ? users.size() : 0) + " users" +
                ", total=" + total +
                ", skip=" + skip +
                ", limit=" + limit +
                '}';
    }
}