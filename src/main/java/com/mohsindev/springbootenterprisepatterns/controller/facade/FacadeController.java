package com.mohsindev.springbootenterprisepatterns.controller.facade;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.facade.scenario.FacadeScenario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for demonstrating Facade pattern.
 * 
 * ========================================================================
 * PATTERN DEFINITION
 * ========================================================================
 * Provides a unified interface to a set of interfaces in a subsystem.
 * Facade defines a higher-level interface that makes the subsystem easier to use.
 * 
 * ========================================================================
 * USE CASES
 * ========================================================================
 * 1. Simplified Trading API: Hides validation, risk, repository, events
 * 2. API Gateways: Simplify microservices interactions
 * 3. Library Wrappers: Simplify complex library APIs
 * 4. Legacy System Integration: Provide modern interface to legacy systems
 * 5. Service Layers: Simplify business service interactions
 * 
 * ========================================================================
 * WHEN TO USE
 * ========================================================================
 * • Need to simplify complex subsystem
 * • Want to provide simple interface to clients
 * • Need to decouple clients from subsystem
 * • Want to hide subsystem complexity
 * • Need to reduce coupling
 * 
 * ========================================================================
 * SOLID PRINCIPLES
 * ========================================================================
 * • Single Responsibility: Provides simplified interface
 * • Facade Pattern: Hides subsystem complexity
 * 
 * ========================================================================
 * IMPORTANCE SCORE: 8/10
 * ========================================================================
 * Very common in enterprise applications.
 * Essential for simplifying complex subsystems.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/facade")
@RequiredArgsConstructor
public class FacadeController {
    
    private final FacadeScenario scenario;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            PatternDemoResponse response = scenario.runDemo();
            if (metricsService != null) {
                metricsService.trackPatternExecution("facade", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in facade pattern demo", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("facade", 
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
                metricsService.trackPatternExecution("facade", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in facade pattern test", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("facade", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
}