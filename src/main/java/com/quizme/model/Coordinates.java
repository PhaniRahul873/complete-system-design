package com.quizme.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;

/**
 * Coordinates information embedded in User entity
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@Embeddable
public class Coordinates {
    
    @Column(name = "coord_lat")
    private String lat;
    
    @Column(name = "coord_lng")
    private String lng;
    
    // Constructors
    public Coordinates() {}
    
    public Coordinates(String lat, String lng) {
        this.lat = lat;
        this.lng = lng;
    }
    
    // Getters and Setters
    public String getLat() {
        return lat;
    }
    
    public void setLat(String lat) {
        this.lat = lat;
    }
    
    public String getLng() {
        return lng;
    }
    
    public void setLng(String lng) {
        this.lng = lng;
    }
    
    @Override
    public String toString() {
        return "Coordinates{" +
                "lat='" + lat + '\'' +
                ", lng='" + lng + '\'' +
                '}';
    }
}