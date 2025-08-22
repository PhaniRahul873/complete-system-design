package com.quizme.exception;

/**
 * Exception thrown when external API calls fail
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
public class ExternalApiException extends RuntimeException {
    
    public ExternalApiException(String message) {
        super(message);
    }
    
    public ExternalApiException(String message, Throwable cause) {
        super(message, cause);
    }
}