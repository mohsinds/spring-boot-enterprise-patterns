package com.mohsindev.springbootenterprisepatterns.services.singleton.scenario;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.TestCheck;
import com.mohsindev.springbootenterprisepatterns.services.singleton.contract.ConfigurationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scenario class for demonstrating and testing Singleton pattern.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SingletonScenario {
    
    private final ConfigurationService configService;
    
    /**
     * Demo: Show singleton behavior - same instance ID across multiple calls.
     */
    public PatternDemoResponse runDemo() {
        List<Map<String, Object>> results = new ArrayList<>();
        
        // Access the service multiple times
        for (int i = 0; i < 5; i++) {
            String configValue = configService.getValue("TradingApiUrl");
            Map<String, Object> callResult = new HashMap<>();
            callResult.put("call", i + 1);
            callResult.put("instanceId", configService.getInstanceId());
            callResult.put("configValue", configValue);
            callResult.put("accessCount", configService.getAccessCount());
            results.add(callResult);
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("instanceId", configService.getInstanceId());
        result.put("calls", results);
        result.put("note", "In a distributed system (Kubernetes), each pod would have its own singleton instance. " +
                "Use database constraints, optimistic concurrency, or distributed locks for cross-instance coordination.");
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("threadSafe", true);
        metadata.put("scalabilityNote", "Singleton per instance only; not suitable for distributed coordination");
        
        return PatternDemoResponse.builder()
                .pattern("Singleton")
                .description("Demonstrates singleton pattern: same instance ID across multiple calls, shared state (access count).")
                .result(result)
                .metadata(metadata)
                .build();
    }
    
    /**
     * Test: Verify singleton behavior.
     */
    public PatternTestResponse runTest() {
        List<TestCheck> checks = new ArrayList<>();
        
        // Check 1: Instance ID should remain constant
        String instanceId1 = configService.getInstanceId();
        String instanceId2 = configService.getInstanceId();
        checks.add(TestCheck.builder()
                .name("Instance ID Consistency")
                .pass(instanceId1.equals(instanceId2))
                .details(String.format("Instance IDs match: %s", instanceId1))
                .build());
        
        // Check 2: Access count should increment
        int accessCount1 = configService.getAccessCount();
        configService.getValue("TestKey");
        int accessCount2 = configService.getAccessCount();
        checks.add(TestCheck.builder()
                .name("Access Count Increment")
                .pass(accessCount2 > accessCount1)
                .details(String.format("Access count increased from %d to %d", accessCount1, accessCount2))
                .build());
        
        // Check 3: Configuration values should be accessible
        String apiUrl = configService.getValue("TradingApiUrl");
        checks.add(TestCheck.builder()
                .name("Configuration Access")
                .pass(apiUrl != null && !apiUrl.isEmpty())
                .details(String.format("Retrieved config value: %s", apiUrl))
                .build());
        
        boolean allPassed = checks.stream().allMatch(TestCheck::getPass);
        
        return PatternTestResponse.builder()
                .pattern("Singleton")
                .status(allPassed ? "PASS" : "FAIL")
                .checks(checks)
                .build();
    }
}