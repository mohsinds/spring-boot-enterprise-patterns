package com.mohsindev.springbootenterprisepatterns.services.decorator.scenario;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.TestCheck;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentRequest;
import com.mohsindev.springbootenterprisepatterns.dto.PaymentResponse;
import com.mohsindev.springbootenterprisepatterns.services.decorator.PaymentService;
import com.mohsindev.springbootenterprisepatterns.services.decorator.impl.BasicPaymentService;
import com.mohsindev.springbootenterprisepatterns.services.decorator.impl.LoggingPaymentServiceDecorator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scenario class for demonstrating and testing Decorator pattern.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DecoratorScenario {
    
    /**
     * Demo: Show decorator pattern with layered behavior.
     */
    public PatternDemoResponse runDemo() {
        List<Map<String, Object>> results = new ArrayList<>();
        
        PaymentRequest request = PaymentRequest.builder()
                .paymentMethod("CREDIT_CARD")
                .amount(100.50)
                .cardNumber("1234567890123456")
                .build();
        
        // Basic service without decoration
        PaymentService basicService = new BasicPaymentService();
        PaymentResponse basicResponse = basicService.processPayment(request);
        
        results.add(Map.of(
                "service", "Basic Payment Service",
                "response", basicResponse,
                "features", List.of("Core payment processing")
        ));
        
        // Decorated service with logging
        PaymentService decoratedService = new LoggingPaymentServiceDecorator(basicService);
        PaymentResponse decoratedResponse = decoratedService.processPayment(request);
        
        results.add(Map.of(
                "service", "Decorated Payment Service (with Logging)",
                "response", decoratedResponse,
                "features", List.of("Core payment processing", "Request/Response logging")
        ));
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("useCase", "Cross-cutting concerns (logging, metrics, retries)");
        metadata.put("benefits", List.of(
                "Dynamic behavior addition",
                "No core service modification",
                "Composable decorators",
                "Separation of concerns"
        ));
        
        return PatternDemoResponse.builder()
                .pattern("Decorator")
                .description("Adds behavior to objects dynamically without modifying their structure")
                .result(results)
                .metadata(metadata)
                .build();
    }
    
    /**
     * Test: Verify decorator pattern behavior.
     */
    public PatternTestResponse runTest() {
        List<TestCheck> checks = new ArrayList<>();
        
        PaymentRequest request = PaymentRequest.builder()
                .paymentMethod("CREDIT_CARD")
                .amount(50.0)
                .cardNumber("1234567890123456")
                .build();
        
        // Test 1: Basic service works
        PaymentService basicService = new BasicPaymentService();
        PaymentResponse basicResponse = basicService.processPayment(request);
        
        checks.add(TestCheck.builder()
                .name("Basic Service Functionality")
                .pass(basicResponse.getSuccess() != null && basicResponse.getSuccess())
                .details("Basic service processes payment successfully")
                .build());
        
        // Test 2: Decorator enhances without breaking
        PaymentService decoratedService = new LoggingPaymentServiceDecorator(basicService);
        PaymentResponse decoratedResponse = decoratedService.processPayment(request);
        
        checks.add(TestCheck.builder()
                .name("Decorator Enhancement")
                .pass(decoratedResponse.getSuccess() != null && decoratedResponse.getSuccess())
                .details("Decorated service maintains functionality while adding behavior")
                .build());
        
        // Test 3: Decorator is composable
        PaymentService doubleDecorated = new LoggingPaymentServiceDecorator(
                new LoggingPaymentServiceDecorator(basicService));
        PaymentResponse doubleResponse = doubleDecorated.processPayment(request);
        
        checks.add(TestCheck.builder()
                .name("Decorator Composability")
                .pass(doubleResponse.getSuccess() != null && doubleResponse.getSuccess())
                .details("Multiple decorators can be chained")
                .build());
        
        boolean allPassed = checks.stream().allMatch(TestCheck::getPass);
        
        return PatternTestResponse.builder()
                .pattern("Decorator")
                .status(allPassed ? "PASS" : "FAIL")
                .checks(checks)
                .build();
    }
}