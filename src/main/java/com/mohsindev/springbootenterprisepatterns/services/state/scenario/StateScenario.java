package com.mohsindev.springbootenterprisepatterns.services.state.scenario;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.TestCheck;
import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.state.OrderStateContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scenario class for demonstrating and testing State pattern.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class StateScenario {
    
    private final OrderStateContext stateContext;
    
    /**
     * Demo: Show state pattern with order lifecycle transitions.
     */
    public PatternDemoResponse runDemo() {
        List<Map<String, Object>> results = new ArrayList<>();
        
        Order order = Order.builder()
                .orderId("ORD-001")
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(150.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        // Initial state
        results.add(Map.of(
                "state", "PENDING",
                "order", order,
                "description", "Order created in PENDING state"
        ));
        
        // Transition to PLACED
        stateContext.place(order);
        results.add(Map.of(
                "state", order.getStatus(),
                "order", order,
                "description", "Order placed, state transitioned to PLACED"
        ));
        
        // Transition to FILLED
        stateContext.fill(order);
        results.add(Map.of(
                "state", order.getStatus(),
                "order", order,
                "description", "Order filled, state transitioned to FILLED"
        ));
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("useCase", "Order Lifecycle State Machine");
        metadata.put("benefits", List.of(
                "State-specific behavior",
                "Validated transitions",
                "Prevents invalid operations",
                "Encapsulated state logic"
        ));
        
        return PatternDemoResponse.builder()
                .pattern("State")
                .description("Encapsulates state-specific behavior and manages state transitions")
                .result(results)
                .metadata(metadata)
                .build();
    }
    
    /**
     * Test: Verify state pattern behavior.
     */
    public PatternTestResponse runTest() {
        List<TestCheck> checks = new ArrayList<>();
        
        Order order = Order.builder()
                .orderId("TEST-001")
                .accountId("ACC-001")
                .symbol("TEST")
                .side(OrderSide.BUY)
                .quantity(10.0)
                .price(100.0)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        
        // Test 1: State transition PENDING -> PLACED
        stateContext.place(order);
        checks.add(TestCheck.builder()
                .name("State Transition: PENDING -> PLACED")
                .pass(order.getStatus() == OrderStatus.PLACED)
                .details("Order successfully transitioned from PENDING to PLACED")
                .build());
        
        // Test 2: State transition PLACED -> FILLED
        stateContext.fill(order);
        checks.add(TestCheck.builder()
                .name("State Transition: PLACED -> FILLED")
                .pass(order.getStatus() == OrderStatus.FILLED)
                .details("Order successfully transitioned from PLACED to FILLED")
                .build());
        
        // Test 3: Invalid operation (cannot place already placed order)
        Order placedOrder = Order.builder()
                .orderId("TEST-002")
                .accountId("ACC-001")
                .symbol("TEST")
                .side(OrderSide.BUY)
                .quantity(10.0)
                .price(100.0)
                .status(OrderStatus.PLACED)
                .createdAt(LocalDateTime.now())
                .build();
        
        try {
            stateContext.place(placedOrder);
            checks.add(TestCheck.builder()
                    .name("Invalid State Transition Prevention")
                    .pass(false)
                    .details("Should have thrown exception for invalid transition")
                    .build());
        } catch (IllegalStateException e) {
            checks.add(TestCheck.builder()
                    .name("Invalid State Transition Prevention")
                    .pass(true)
                    .details("Invalid state transition correctly prevented: " + e.getMessage())
                    .build());
        }
        
        boolean allPassed = checks.stream().allMatch(TestCheck::getPass);
        
        return PatternTestResponse.builder()
                .pattern("State")
                .status(allPassed ? "PASS" : "FAIL")
                .checks(checks)
                .build();
    }
}