package com.mohsindev.springbootenterprisepatterns.controller.chainofresponsibility;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.scenario.ChainOfResponsibilityScenario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for demonstrating Chain of Responsibility pattern.
 * 
 * ========================================================================
 * PATTERN DEFINITION
 * ========================================================================
 * Passes a request along a chain of handlers. Each handler decides either
 * to process the request or pass it to the next handler in the chain.
 * 
 * ========================================================================
 * USE CASES
 * ========================================================================
 * 1. Validation Pipeline: Basic -> Risk -> Account validation
 * 2. Request Processing: Authentication -> Authorization -> Rate Limiting
 * 3. Error Handling: Try handler chain until one handles the error
 * 4. Middleware Chains: HTTP request processing pipeline
 * 5. Approval Workflows: Multi-level approval chains
 * 
 * ========================================================================
 * WHEN TO USE
 * ========================================================================
 * • Multiple handlers can process a request
 * • Want to decouple sender from receivers
 * • Need dynamic handler composition
 * • Want to process request sequentially
 * • Need early termination on failure
 * 
 * ========================================================================
 * SOLID PRINCIPLES
 * ========================================================================
 * • Single Responsibility: Each handler has one responsibility
 * • Open/Closed: Add new handlers without modifying existing ones
 * • Dependency Inversion: Handlers depend on abstraction
 * 
 * ========================================================================
 * IMPORTANCE SCORE: 7/10
 * ========================================================================
 * Common in middleware and validation scenarios.
 * Useful for understanding request processing pipelines.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/chain-of-responsibility")
@RequiredArgsConstructor
public class ChainOfResponsibilityController {
    
    private final ChainOfResponsibilityScenario scenario;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    /**
     * Demonstrates chain of responsibility with validation pipeline.
     * 
     * @return Pattern demonstration response
     */
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            PatternDemoResponse response = scenario.runDemo();
            if (metricsService != null) {
                metricsService.trackPatternExecution("chain-of-responsibility", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in chain of responsibility pattern demo", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("chain-of-responsibility", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
    
    /**
     * Runs tests to verify chain of responsibility implementation.
     * 
     * @return Pattern test response
     */
    @GetMapping("/test")
    public ResponseEntity<PatternTestResponse> test() {
        long startTime = System.currentTimeMillis();
        try {
            PatternTestResponse response = scenario.runTest();
            if (metricsService != null) {
                metricsService.trackPatternExecution("chain-of-responsibility", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in chain of responsibility pattern test", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("chain-of-responsibility", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
}