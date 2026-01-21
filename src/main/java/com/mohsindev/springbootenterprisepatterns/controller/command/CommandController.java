package com.mohsindev.springbootenterprisepatterns.controller.command;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.command.scenario.CommandScenario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for demonstrating Command pattern.
 * 
 * ========================================================================
 * PATTERN DEFINITION
 * ========================================================================
 * Encapsulates a request as an object, allowing parameterization, queuing,
 * logging, and undo operations.
 * 
 * ========================================================================
 * USE CASES
 * ========================================================================
 * 1. Order Management: Place, cancel, replace orders with undo and audit
 * 2. Transaction Processing: Commands for financial transactions with rollback
 * 3. Workflow Engines: Commands for business process steps
 * 4. Undo/Redo Systems: Trading platform order cancellation and redo
 * 5. Audit Logging: All operations logged as commands for compliance
 * 
 * ========================================================================
 * WHEN TO USE
 * ========================================================================
 * • Need to queue, log, or undo operations
 * • Want to parameterize objects with operations
 * • Need to support macro operations (command sequences)
 * • Want to decouple invoker from receiver
 * • Need audit trail or transaction support
 * 
 * ========================================================================
 * SOLID PRINCIPLES
 * ========================================================================
 * • Single Responsibility: Each command handles one operation
 * • Open/Closed: Add new commands without modifying invoker
 * • Liskov Substitution: All commands are interchangeable
 * • Dependency Inversion: Invoker depends on Command abstraction
 * 
 * ========================================================================
 * IMPORTANCE SCORE: 9/10
 * ========================================================================
 * Very common in interviews, especially for system design. Critical for
 * understanding undo/redo, queuing, and audit requirements.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/command")
@RequiredArgsConstructor
public class CommandController {
    
    private final CommandScenario scenario;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    /**
     * Demonstrates command pattern with execute and undo operations.
     * 
     * @return Pattern demonstration response
     */
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            PatternDemoResponse response = scenario.runDemo();
            if (metricsService != null) {
                metricsService.trackPatternExecution("command", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in command pattern demo", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("command", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
    
    /**
     * Runs tests to verify command pattern implementation.
     * 
     * @return Pattern test response
     */
    @GetMapping("/test")
    public ResponseEntity<PatternTestResponse> test() {
        long startTime = System.currentTimeMillis();
        try {
            PatternTestResponse response = scenario.runTest();
            if (metricsService != null) {
                metricsService.trackPatternExecution("command", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in command pattern test", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("command", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
}