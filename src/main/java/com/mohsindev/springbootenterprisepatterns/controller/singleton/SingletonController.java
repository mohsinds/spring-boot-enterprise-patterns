package com.mohsindev.springbootenterprisepatterns.controller.singleton;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.infrastructure.MetricsService;
import com.mohsindev.springbootenterprisepatterns.services.singleton.scenario.SingletonScenario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for demonstrating Singleton pattern.
 * 
 * PATTERN DEFINITION:
 * Ensures a class has only one instance and provides global access to it.
 * 
 * WHEN TO USE:
 * • Need exactly one instance of a class
 * • Global access point required
 * • Expensive object creation (database connections, configuration)
 * • Control access to shared resource
 * 
 * IMPORTANCE SCORE: 7/10
 */
@Slf4j
@RestController
@RequestMapping("/api/patterns/singleton")
@RequiredArgsConstructor
public class SingletonController {
    
    private final SingletonScenario scenario;
    @Autowired(required = false)
    private MetricsService metricsService;
    
    @GetMapping("/demo")
    public ResponseEntity<PatternDemoResponse> demo() {
        long startTime = System.currentTimeMillis();
        try {
            PatternDemoResponse response = scenario.runDemo();
            if (metricsService != null) {
                metricsService.trackPatternExecution("singleton", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            if (metricsService != null) {
                metricsService.trackPatternExecution("singleton", 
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
                metricsService.trackPatternExecution("singleton", 
                        System.currentTimeMillis() - startTime, true);
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            if (metricsService != null) {
                metricsService.trackPatternExecution("singleton", 
                        System.currentTimeMillis() - startTime, false);
            }
            throw e;
        }
    }
}