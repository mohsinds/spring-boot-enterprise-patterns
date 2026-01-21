package com.mohsindev.springbootenterprisepatterns.controller.decorator;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.decorator.scenario.DecoratorScenario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for demonstrating Decorator pattern.
 * 
 * ========================================================================
 * PATTERN DEFINITION
 * ========================================================================
 * Attaches additional responsibilities to an object dynamically. Decorators
 * provide a flexible alternative to subclassing for extending functionality.
 * 
 * ========================================================================
 * USE CASES
 * ========================================================================
 * 1. Cross-cutting Concerns: Logging, metrics, retries, caching
 * 2. Payment Processing: Add validation, fraud checks, logging layers
 * 3. Data Processing: Add encryption, compression, validation layers
 * 4. API Clients: Add retry logic, circuit breakers, rate limiting
 * 5. Security: Add authentication, authorization, audit layers
 * 
 * ========================================================================
 * WHEN TO USE
 * ========================================================================
 * • Need to add behavior to objects at runtime
 * • Want to avoid subclass explosion
 * • Need to add/remove responsibilities dynamically
 * • Want to keep core service clean
 * • Need composable behavior layers
 * 
 * ========================================================================
 * SOLID PRINCIPLES
 * ========================================================================
 * • Single Responsibility: Each decorator adds one concern
 * • Open/Closed: Extend behavior without modifying core
 * • Liskov Substitution: Decorators are substitutable
 * • Dependency Inversion: Depends on service abstraction
 * 
 * ========================================================================
 * IMPORTANCE SCORE: 8/10
 * ========================================================================
 * Common in enterprise applications for cross-cutting concerns.
 * Essential for understanding dynamic behavior composition.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/decorator")
@RequiredArgsConstructor
public class DecoratorController {
    
    private final DecoratorScenario scenario;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    /**
     * Demonstrates decorator pattern with layered behavior.
     * 
     * @return Pattern demonstration response
     */
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            PatternDemoResponse response = scenario.runDemo();
            if (metricsService != null) {
                metricsService.trackPatternExecution("decorator", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in decorator pattern demo", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("decorator", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
    
    /**
     * Runs tests to verify decorator pattern implementation.
     * 
     * @return Pattern test response
     */
    @GetMapping("/test")
    public ResponseEntity<PatternTestResponse> test() {
        long startTime = System.currentTimeMillis();
        try {
            PatternTestResponse response = scenario.runTest();
            if (metricsService != null) {
                metricsService.trackPatternExecution("decorator", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in decorator pattern test", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("decorator", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
}