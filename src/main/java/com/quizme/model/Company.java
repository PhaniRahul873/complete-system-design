package com.quizme.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;

/**
 * Company information embedded in User entity
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@Embeddable
public class Company {
    
    @Column(name = "company_address")
    private String address;
    
    @Column(name = "company_department")
    private String department;
    
    @Column(name = "company_name")
    private String name;
    
    @Column(name = "company_title")
    private String title;
    
    // Constructors
    public Company() {}
    
    public Company(String address, String department, String name, String title) {
        this.address = address;
        this.department = department;
        this.name = name;
        this.title = title;
    }
    
    // Getters and Setters
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    @Override
    public String toString() {
        return "Company{" +
                "address='" + address + '\'' +
                ", department='" + department + '\'' +
                ", name='" + name + '\'' +
                ", title='" + title + '\'' +
                '}';
    }
}