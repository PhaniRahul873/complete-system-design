package com.quizme.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;

/**
 * Bank information embedded in User entity
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@Embeddable
public class Bank {
    
    @Column(name = "card_expire")
    private String cardExpire;
    
    @Column(name = "card_number")
    private String cardNumber;
    
    @Column(name = "card_type")
    private String cardType;
    
    @Column(name = "currency")
    private String currency;
    
    @Column(name = "iban")
    private String iban;
    
    // Constructors
    public Bank() {}
    
    public Bank(String cardExpire, String cardNumber, String cardType, String currency, String iban) {
        this.cardExpire = cardExpire;
        this.cardNumber = cardNumber;
        this.cardType = cardType;
        this.currency = currency;
        this.iban = iban;
    }
    
    // Getters and Setters
    public String getCardExpire() {
        return cardExpire;
    }
    
    public void setCardExpire(String cardExpire) {
        this.cardExpire = cardExpire;
    }
    
    public String getCardNumber() {
        return cardNumber;
    }
    
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    
    public String getCardType() {
        return cardType;
    }
    
    public void setCardType(String cardType) {
        this.cardType = cardType;
    }
    
    public String getCurrency() {
        return currency;
    }
    
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    
    public String getIban() {
        return iban;
    }
    
    public void setIban(String iban) {
        this.iban = iban;
    }
    
    @Override
    public String toString() {
        return "Bank{" +
                "cardExpire='" + cardExpire + '\'' +
                ", cardNumber='" + cardNumber + '\'' +
                ", cardType='" + cardType + '\'' +
                ", currency='" + currency + '\'' +
                ", iban='" + iban + '\'' +
                '}';
    }
}