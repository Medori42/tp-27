package com.medori42.pricing.web;

import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ThreadLocalRandom;

/**
 * REST Controller for retrieving book pricing.
 * Simulates random failures for testing resilience mechanisms.
 * 
 * @author Medori42
 */
@RestController
@RequestMapping("/api/prices")
public class PricingController {

    private static final double BASE_PRICE = 50.0;
    private static final double PRICE_MODIFIER = 5.0;

    /**
     * Retrieves the price for a specific book.
     * 
     * @param bookId       the ID of the book
     * @param forceFailure if true, forces an intentional failure
     * @return the calculated price
     * @throws IllegalStateException if a failure is triggered (intentional or
     *                               random)
     */
    @GetMapping("/{bookId}")
    public double getBookPrice(@PathVariable long bookId,
            @RequestParam(name = "fail", defaultValue = "false") boolean forceFailure) {

        if (forceFailure) {
            throw new IllegalStateException("Intentional pricing service failure triggered");
        }

        // Simulate 30% random failure rate for testing circuit breakers
        if (ThreadLocalRandom.current().nextInt(100) < 30) {
            throw new IllegalStateException("System encountered a random pricing failure");
        }

        return BASE_PRICE + (bookId % 10) * PRICE_MODIFIER;
    }
}
