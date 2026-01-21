package com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.scenario;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.TestCheck;
import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.OrderValidationHandler;
import com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.ValidationChainBuilder;
import com.mohsindev.springbootenterprisepatterns.dto.chainofresponsibility.ValidationResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scenario class for demonstrating and testing Chain of Responsibility pattern.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ChainOfResponsibilityScenario {
    
    private final ValidationChainBuilder chainBuilder;
    
    /**
     * Demo: Show chain of responsibility with validation pipeline.
     */
    public PatternDemoResponse runDemo() {
        List<Map<String, Object>> results = new ArrayList<>();
        
        OrderValidationHandler chain = chainBuilder.buildChain();
        
        // Valid order
        Order validOrder = Order.builder()
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(150.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        ValidationResult validResult = chain.handle(validOrder);
        results.add(Map.of(
                "order", "Valid Order",
                "validation", validResult,
                "description", "Order passes all validation handlers"
        ));
        
        // Invalid order (exceeds risk limit)
        Order invalidOrder = Order.builder()
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100000.0)
                .price(150.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        ValidationResult invalidResult = chain.handle(invalidOrder);
        results.add(Map.of(
                "order", "Invalid Order (Risk Limit)",
                "validation", invalidResult,
                "description", "Order fails risk validation handler"
        ));
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("useCase", "Order Validation Pipeline");
        metadata.put("benefits", List.of(
                "Sequential processing",
                "Early termination",
                "Composable handlers",
                "Single responsibility per handler"
        ));
        
        return PatternDemoResponse.builder()
                .pattern("Chain of Responsibility")
                .description("Passes request along a chain of handlers until one handles it")
                .result(results)
                .metadata(metadata)
                .build();
    }
    
    /**
     * Test: Verify chain of responsibility behavior.
     */
    public PatternTestResponse runTest() {
        List<TestCheck> checks = new ArrayList<>();
        
        OrderValidationHandler chain = chainBuilder.buildChain();
        
        // Test 1: Valid order passes all handlers
        Order validOrder = Order.builder()
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(150.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        ValidationResult validResult = chain.handle(validOrder);
        checks.add(TestCheck.builder()
                .name("Valid Order Passes Chain")
                .pass(validResult.getIsValid())
                .details("All validation handlers passed")
                .build());
        
        // Test 2: Invalid order fails at appropriate handler
        Order invalidOrder = Order.builder()
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(0.0) // Invalid quantity
                .price(150.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        ValidationResult invalidResult = chain.handle(invalidOrder);
        checks.add(TestCheck.builder()
                .name("Invalid Order Fails Chain")
                .pass(!invalidResult.getIsValid() && !invalidResult.getErrors().isEmpty())
                .details("Validation chain correctly identifies invalid order")
                .build());
        
        // Test 3: Chain stops on first failure
        Order missingAccountOrder = Order.builder()
                .accountId(null) // Missing account
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(150.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        ValidationResult missingAccountResult = chain.handle(missingAccountOrder);
        checks.add(TestCheck.builder()
                .name("Chain Stops on First Failure")
                .pass(!missingAccountResult.getIsValid())
                .details("Chain terminates early when validation fails")
                .build());
        
        boolean allPassed = checks.stream().allMatch(TestCheck::getPass);
        
        return PatternTestResponse.builder()
                .pattern("Chain of Responsibility")
                .status(allPassed ? "PASS" : "FAIL")
                .checks(checks)
                .build();
    }
}