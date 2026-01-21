package com.mohsindev.springbootenterprisepatterns.controller.repository;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.repository.scenario.RepositoryScenario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for demonstrating Repository pattern.
 * 
 * ========================================================================
 * PATTERN DEFINITION
 * ========================================================================
 * Abstracts data access layer and provides collection-like interface for
 * accessing domain objects. Mediates between domain and data mapping layers.
 * 
 * ========================================================================
 * USE CASES
 * ========================================================================
 * 1. Data Access Abstraction: Hide persistence implementation details
 * 2. Testing: Easy to swap with in-memory implementation
 * 3. Multiple Data Sources: Switch between databases, APIs, files
 * 4. Domain-Driven Design: Repository as part of DDD architecture
 * 5. Unit of Work: Coordinate transactions across repositories
 * 
 * ========================================================================
 * WHEN TO USE
 * ========================================================================
 * • Need to abstract data access layer
 * • Want to decouple domain from persistence
 * • Need to swap data sources easily
 * • Want to enable testing with mock repositories
 * • Following Domain-Driven Design
 * 
 * ========================================================================
 * SOLID PRINCIPLES
 * ========================================================================
 * • Single Responsibility: Handles data access only
 * • Dependency Inversion: Depends on repository abstraction
 * 
 * ========================================================================
 * IMPORTANCE SCORE: 9/10
 * ========================================================================
 * Essential in enterprise applications and DDD.
 * Critical for testability and maintainability.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/repository")
@RequiredArgsConstructor
public class RepositoryController {
    
    private final RepositoryScenario scenario;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            PatternDemoResponse response = scenario.runDemo();
            if (metricsService != null) {
                metricsService.trackPatternExecution("repository", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in repository pattern demo", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("repository", 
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
                metricsService.trackPatternExecution("repository", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in repository pattern test", e);
            if (metricsService != null) {
                metricsService.trackPatternExecution("repository", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
}