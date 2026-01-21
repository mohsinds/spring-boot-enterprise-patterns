package com.mohsindev.springbootenterprisepatterns.controller.mediator;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.mediator.scenario.MediatorScenario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for demonstrating Mediator pattern.
 * 
 * ========================================================================
 * PATTERN DEFINITION
 * ========================================================================
 * Defines an object that encapsulates how a set of objects interact.
 * Mediator promotes loose coupling by keeping objects from referring to
 * each other explicitly.
 * 
 * ========================================================================
 * USE CASES
 * ========================================================================
 * 1. Order Processing: Coordinates validation, risk, repository, events
 * 2. Chat Systems: Mediates messages between users
 * 3. Workflow Engines: Coordinates workflow steps
 * 4. UI Components: Coordinates interactions between UI elements
 * 5. Microservices: Coordinates service interactions
 * 
 * ========================================================================
 * WHEN TO USE
 * ========================================================================
 * • Many-to-many relationships between objects
 * • Want to reduce coupling between components
 * • Need centralized workflow coordination
 * • Complex interactions between components
 * • Want to simplify component communication
 * 
 * ========================================================================
 * SOLID PRINCIPLES
 * ========================================================================
 * • Single Responsibility: Mediator handles coordination
 * • Dependency Inversion: Components depend on mediator abstraction
 * 
 * ========================================================================
 * IMPORTANCE SCORE: 7/10
 * ========================================================================
 * Useful for reducing coupling in complex systems.
 * Common in workflow and coordination scenarios.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/mediator")
@RequiredArgsConstructor
public class MediatorController {
    
    private final MediatorScenario scenario;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            PatternDemoResponse response = scenario.runDemo();
            if (metricsService != null) {
                metricsService.trackPatternExecution("mediator", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in mediator pattern demo", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("mediator", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
    
    @GetMapping("/test")
    public ResponseEntity<PatternTestResponse> test() {
        long startTime = System.currentTimeMillis();
        try {
            PatternTestResponse response = scenario.runTest();
            if (metricsService != null) {
                metricsService.trackPatternExecution("mediator", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in mediator pattern test", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("mediator", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
}