package com.mohsindev.springbootenterprisepatterns.controller.prototype;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.prototype.scenario.PrototypeScenario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for demonstrating Prototype pattern.
 * 
 * ========================================================================
 * PATTERN DEFINITION
 * ========================================================================
 * Creates objects by cloning existing instances rather than creating new
 * ones from scratch. Useful when object creation is expensive.
 * 
 * ========================================================================
 * USE CASES
 * ========================================================================
 * 1. Order Snapshots: Create audit snapshots of orders
 * 2. Backtesting: Clone orders for historical analysis
 * 3. Template Objects: Clone from templates
 * 4. State Preservation: Deep copy for state management
 * 5. Performance: Avoid expensive object creation
 * 
 * ========================================================================
 * WHEN TO USE
 * ========================================================================
 * • Object creation is expensive
 * • Need to create objects similar to existing ones
 * • Want to avoid subclassing
 * • Need deep copying
 * • Template-based object creation
 * 
 * ========================================================================
 * SOLID PRINCIPLES
 * ========================================================================
 * • Single Responsibility: Handles cloning only
 * • Open/Closed: Can extend cloning behavior
 * 
 * ========================================================================
 * IMPORTANCE SCORE: 6/10
 * ========================================================================
 * Less common but useful for cloning scenarios.
 * Important for understanding object copying strategies.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/prototype")
@RequiredArgsConstructor
public class PrototypeController {
    
    private final PrototypeScenario scenario;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            PatternDemoResponse response = scenario.runDemo();
            if (metricsService != null) {
                metricsService.trackPatternExecution("prototype", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in prototype pattern demo", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("prototype", 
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
                metricsService.trackPatternExecution("prototype", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in prototype pattern test", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("prototype", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
}