package com.mohsindev.springbootenterprisepatterns.services.mediator.scenario;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.TestCheck;
import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.mediator.IMediator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scenario class for demonstrating and testing Mediator pattern.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MediatorScenario {
    
    private final IMediator orderMediator;
    
    /**
     * Demo: Show mediator pattern coordinating multiple components.
     */
    public PatternDemoResponse runDemo() {
        List<Map<String, Object>> results = new ArrayList<>();
        
        Order order = Order.builder()
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(150.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        // Mediator coordinates: validation -> repository -> events
        orderMediator.placeOrder(order);
        
        results.add(Map.of(
                "action", "Place Order via Mediator",
                "order", order,
                "description", "Mediator coordinated validation, repository, and event publishing"
        ));
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("useCase", "Order Processing Workflow Coordination");
        metadata.put("benefits", List.of(
                "Reduced coupling",
                "Centralized workflow",
                "Simplified component interactions",
                "Easy to modify workflow"
        ));
        
        return PatternDemoResponse.builder()
                .pattern("Mediator")
                .description("Reduces many-to-many dependencies by coordinating components through a mediator")
                .result(results)
                .metadata(metadata)
                .build();
    }
    
    /**
     * Test: Verify mediator pattern behavior.
     */
    public PatternTestResponse runTest() {
        List<TestCheck> checks = new ArrayList<>();
        
        Order order = Order.builder()
                .accountId("ACC-001")
                .symbol("TEST")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(100.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        // Test 1: Mediator coordinates workflow
        orderMediator.placeOrder(order);
        checks.add(TestCheck.builder()
                .name("Mediator Coordinates Workflow")
                .pass(order.getStatus() == OrderStatus.PLACED || order.getStatus() == OrderStatus.REJECTED)
                .details("Mediator successfully coordinated order placement workflow")
                .build());
        
        // Test 2: Invalid order is rejected
        Order invalidOrder = Order.builder()
                .accountId(null) // Invalid
                .symbol("TEST")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(100.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        orderMediator.placeOrder(invalidOrder);
        checks.add(TestCheck.builder()
                .name("Mediator Handles Invalid Orders")
                .pass(invalidOrder.getStatus() == OrderStatus.REJECTED)
                .details("Mediator correctly rejected invalid order")
                .build());
        
        boolean allPassed = checks.stream().allMatch(TestCheck::getPass);
        
        return PatternTestResponse.builder()
                .pattern("Mediator")
                .status(allPassed ? "PASS" : "FAIL")
                .checks(checks)
                .build();
    }
}