package com.mohsindev.springbootenterprisepatterns.controller.state;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.state.scenario.StateScenario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for demonstrating State pattern.
 * 
 * ========================================================================
 * PATTERN DEFINITION
 * ========================================================================
 * Encapsulates state-specific behavior and manages state transitions.
 * Allows an object to alter its behavior when its internal state changes.
 * 
 * ========================================================================
 * USE CASES
 * ========================================================================
 * 1. Order Lifecycle: Pending -> Placed -> Filled/Cancelled
 * 2. Workflow States: Draft -> Review -> Approved -> Published
 * 3. Payment States: Pending -> Processing -> Completed/Failed
 * 4. Document States: Draft -> Submitted -> Reviewed -> Approved
 * 5. Game States: Menu -> Playing -> Paused -> GameOver
 * 
 * ========================================================================
 * WHEN TO USE
 * ========================================================================
 * • Object behavior depends on its state
 * • Need to avoid large conditional statements
 * • State transitions are well-defined
 * • Want to encapsulate state-specific behavior
 * • Need to validate state transitions
 * 
 * ========================================================================
 * SOLID PRINCIPLES
 * ========================================================================
 * • Single Responsibility: Each state handles its own behavior
 * • Open/Closed: Add new states without modifying existing ones
 * • Dependency Inversion: Context depends on State abstraction
 * 
 * ========================================================================
 * IMPORTANCE SCORE: 8/10
 * ========================================================================
 * Common in workflow and lifecycle management systems.
 * Essential for understanding state machines and behavior encapsulation.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/state")
@RequiredArgsConstructor
public class StateController {
    
    private final StateScenario scenario;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    /**
     * Demonstrates state pattern with order lifecycle transitions.
     * 
     * @return Pattern demonstration response
     */
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            PatternDemoResponse response = scenario.runDemo();
            if (metricsService != null) {
                metricsService.trackPatternExecution("state", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in state pattern demo", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("state", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
    
    /**
     * Runs tests to verify state pattern implementation.
     * 
     * @return Pattern test response
     */
    @GetMapping("/test")
    public ResponseEntity<PatternTestResponse> test() {
        long startTime = System.currentTimeMillis();
        try {
            PatternTestResponse response = scenario.runTest();
            if (metricsService != null) {
                metricsService.trackPatternExecution("state", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in state pattern test", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("state", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
}