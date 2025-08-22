package com.quizme.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;

/**
 * Address information embedded in User entity
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@Embeddable
public class Address {
    
    @Column(name = "address_address")
    private String address;
    
    private String city;
    
    @Column(name = "address_lat")
    private String lat;
    
    @Column(name = "address_lng")
    private String lng;
    
    private String postalCode;
    
    private String state;
    
    // Constructors
    public Address() {}
    
    public Address(String address, String city, String lat, String lng, String postalCode, String state) {
        this.address = address;
        this.city = city;
        this.lat = lat;
        this.lng = lng;
        this.postalCode = postalCode;
        this.state = state;
    }
    
    // Getters and Setters
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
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
    
    public String getPostalCode() {
        return postalCode;
    }
    
    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }
    
    public String getState() {
        return state;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    @Override
    public String toString() {
        return "Address{" +
                "address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", lat='" + lat + '\'' +
                ", lng='" + lng + '\'' +
                ", postalCode='" + postalCode + '\'' +
                ", state='" + state + '\'' +
                '}';
    }
}