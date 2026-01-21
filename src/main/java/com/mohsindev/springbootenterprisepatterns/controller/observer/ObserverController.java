package com.mohsindev.springbootenterprisepatterns.controller.observer;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.observer.scenario.ObserverScenario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for demonstrating Observer pattern (Pub-Sub).
 * 
 * ========================================================================
 * PATTERN DEFINITION
 * ========================================================================
 * Defines a one-to-many dependency between objects so that when one object
 * changes state, all its dependents are notified and updated automatically.
 * 
 * ========================================================================
 * USE CASES
 * ========================================================================
 * 1. Domain Events: Order placed, filled, cancelled events with multiple handlers
 * 2. Market Data Distribution: Price updates broadcast to multiple subscribers
 * 3. Audit Logging: Business events trigger audit log entries
 * 4. Notification Systems: User actions trigger email, SMS, push notifications
 * 5. Event Sourcing: Domain events published to event store and handlers
 * 
 * ========================================================================
 * WHEN TO USE
 * ========================================================================
 * • Need to notify multiple objects about state changes
 * • Want to decouple subject from observers
 * • Need event-driven architecture
 * • Want loose coupling between components
 * • Need to broadcast events to multiple subscribers
 * 
 * ========================================================================
 * SOLID PRINCIPLES
 * ========================================================================
 * • Single Responsibility: Each handler has one responsibility
 * • Open/Closed: Add new handlers without modifying publisher
 * • Dependency Inversion: Depends on EventHandler abstraction
 * 
 * ========================================================================
 * IMPORTANCE SCORE: 9/10
 * ========================================================================
 * Extremely common in interviews, especially for event-driven architecture.
 * Critical for understanding pub-sub, domain events, and microservices communication.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/observer")
@RequiredArgsConstructor
public class ObserverController {
    
    private final ObserverScenario scenario;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    /**
     * Demonstrates observer pattern with event publishing and subscribers.
     * 
     * @return Pattern demonstration response
     */
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            PatternDemoResponse response = scenario.runDemo();
            if (metricsService != null) {
                metricsService.trackPatternExecution("observer", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in observer pattern demo", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("observer", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
    
    /**
     * Runs tests to verify observer pattern implementation.
     * 
     * @return Pattern test response
     */
    @GetMapping("/test")
    public ResponseEntity<PatternTestResponse> test() {
        long startTime = System.currentTimeMillis();
        try {
            PatternTestResponse response = scenario.runTest();
            if (metricsService != null) {
                metricsService.trackPatternExecution("observer", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in observer pattern test", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("observer", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
}