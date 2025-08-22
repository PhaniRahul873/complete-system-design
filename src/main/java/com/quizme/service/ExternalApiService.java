package com.quizme.service;

import com.quizme.dto.ExternalUserResponse;
import com.quizme.exception.ExternalApiException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;

/**
 * Service for making calls to external APIs
 * 
 * @author QuizMe Team
 * @version 1.0.0
 */
@Service
public class ExternalApiService {
    
    private static final Logger logger = LoggerFactory.getLogger(ExternalApiService.class);
    
    private final WebClient webClient;
    
    @Value("${external.api.users.url}")
    private String usersApiUrl;
    
    @Value("${external.api.users.timeout}")
    private int timeout;
    
    @Value("${external.api.users.retry.max-attempts}")
    private int maxRetryAttempts;
    
    @Value("${external.api.users.retry.backoff.initial-interval}")
    private long initialInterval;
    
    @Value("${external.api.users.retry.backoff.multiplier}")
    private double multiplier;
    
    @Value("${external.api.users.retry.backoff.max-interval}")
    private long maxInterval;
    
    public ExternalApiService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(10 * 1024 * 1024)) // 10MB
                .build();
    }
    
    /**
     * Fetch users from external API with retry mechanism and timeout
     * 
     * @return ExternalUserResponse containing the users data
     * @throws ExternalApiException if the API call fails
     */
    public ExternalUserResponse fetchUsers() {
        logger.info("Fetching users from external API: {}", usersApiUrl);
        
        return webClient.get()
                .uri(usersApiUrl)
                .retrieve()
                .bodyToMono(ExternalUserResponse.class)
                .timeout(Duration.ofMillis(timeout))
                .retryWhen(Retry.backoff(maxRetryAttempts, Duration.ofMillis(initialInterval))
                        .maxBackoff(Duration.ofMillis(maxInterval))
                        .filter(this::shouldRetry))
                .doOnSuccess(response -> {
                    logger.info("Successfully fetched {} users from external API", 
                            response != null && response.getUsers() != null ? response.getUsers().size() : 0);
                })
                .doOnError(error -> {
                    logger.error("Failed to fetch users from external API: {}", error.getMessage());
                })
                .block();
    }
    
    /**
     * Determine if an error should trigger a retry
     * 
     * @param throwable the error that occurred
     * @return true if retry should be attempted, false otherwise
     */
    private boolean shouldRetry(Throwable throwable) {
        if (throwable instanceof WebClientResponseException) {
            WebClientResponseException webClientException = (WebClientResponseException) throwable;
            HttpStatus status = HttpStatus.valueOf(webClientException.getStatusCode().value());
            
            // Retry on server errors (5xx) and some client errors (429 - Too Many Requests)
            return status.is5xxServerError() || status.equals(HttpStatus.TOO_MANY_REQUESTS);
        }
        
        // Retry on network errors, timeouts, etc.
        return true;
    }
    
    /**
     * Test the external API connectivity
     * 
     * @return true if the API is accessible, false otherwise
     */
    public boolean testApiConnectivity() {
        try {
            logger.info("Testing connectivity to external API: {}", usersApiUrl);
            
            webClient.get()
                    .uri(usersApiUrl)
                    .retrieve()
                    .toBodilessEntity()
                    .timeout(Duration.ofMillis(timeout))
                    .block();
            
            logger.info("External API connectivity test successful");
            return true;
        } catch (Exception e) {
            logger.error("External API connectivity test failed: {}", e.getMessage());
            return false;
        }
    }
}