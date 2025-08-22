package com.quizme.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;

/**
 * Hair information embedded in User entity
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@Embeddable
public class Hair {
    
    @Column(name = "hair_color")
    private String color;
    
    @Column(name = "hair_type")
    private String type;
    
    // Constructors
    public Hair() {}
    
    public Hair(String color, String type) {
        this.color = color;
        this.type = type;
    }
    
    // Getters and Setters
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    @Override
    public String toString() {
        return "Hair{" +
                "color='" + color + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}