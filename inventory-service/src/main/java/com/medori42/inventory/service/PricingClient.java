package com.medori42.inventory.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * REST Client for communicating with the external Pricing Service.
 * Includes resilience patterns such as Retry and Circuit Breaker.
 * 
 * @author Medori42
 */
@Component
public class PricingClient {

    private final RestTemplate restTemplate;
    private final String pricingServiceBaseUrl;

    /**
     * Constructs a new PricingClient.
     * 
     * @param restTemplate          the RestTemplate for HTTP calls
     * @param pricingServiceBaseUrl the base URL of the Pricing Service
     */
    public PricingClient(RestTemplate restTemplate,
            @Value("${pricing.base-url}") String pricingServiceBaseUrl) {
        this.restTemplate = restTemplate;
        this.pricingServiceBaseUrl = pricingServiceBaseUrl;
    }

    /**
     * Fetches the price for a specific book.
     * 
     * @param bookId the ID of the book
     * @return the current price, or 0.0 if not found
     */
    @Retry(name = "pricing")
    @CircuitBreaker(name = "pricing", fallbackMethod = "getFallbackPrice")
    public double getPrice(long bookId) {
        String serviceUrl = pricingServiceBaseUrl + "/api/prices/" + bookId;
        Double bookPrice = restTemplate.getForObject(serviceUrl, Double.class);
        return bookPrice != null ? bookPrice : 0.0;
    }

    /**
     * Fallback method used when the Pricing Service is unavailable or fails.
     * 
     * @param bookId the ID of the book
     * @param error  the exception that triggered the fallback
     * @return a default price of 0.0
     */
    public double getFallbackPrice(long bookId, Throwable error) {
        return 0.0;
    }
}
