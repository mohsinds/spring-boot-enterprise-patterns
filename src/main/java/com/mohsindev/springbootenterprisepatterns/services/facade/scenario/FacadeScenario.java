package com.mohsindev.springbootenterprisepatterns.services.facade.scenario;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.TestCheck;
import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.facade.TradingServiceFacade;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scenario class for demonstrating and testing Facade pattern.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FacadeScenario {
    
    private final TradingServiceFacade tradingFacade;
    
    /**
     * Demo: Show facade pattern simplifying complex subsystem.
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
        
        // Facade hides complexity of validation, risk, repository, events
        Order placedOrder = tradingFacade.placeOrder(order);
        
        results.add(Map.of(
                "action", "Place Order via Facade",
                "order", placedOrder,
                "description", "Facade simplified complex trading subsystem interaction"
        ));
        
        // Retrieve order via facade
        Order retrievedOrder = tradingFacade.getOrder(placedOrder.getOrderId());
        results.add(Map.of(
                "action", "Get Order via Facade",
                "order", retrievedOrder,
                "description", "Facade provides simple interface to repository"
        ));
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("useCase", "Simplified Trading API");
        metadata.put("benefits", List.of(
                "Simplified interface",
                "Hides subsystem complexity",
                "Reduces coupling",
                "Easy to use"
        ));
        
        return PatternDemoResponse.builder()
                .pattern("Facade")
                .description("Provides simplified interface to complex subsystem")
                .result(results)
                .metadata(metadata)
                .build();
    }
    
    /**
     * Test: Verify facade pattern behavior.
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
        
        // Test 1: Facade simplifies order placement
        Order placedOrder = tradingFacade.placeOrder(order);
        checks.add(TestCheck.builder()
                .name("Facade Simplifies Order Placement")
                .pass(placedOrder != null && placedOrder.getStatus() != OrderStatus.PENDING)
                .details("Facade successfully placed order through complex subsystem")
                .build());
        
        // Test 2: Facade simplifies order retrieval
        if (placedOrder != null && placedOrder.getOrderId() != null) {
            Order retrieved = tradingFacade.getOrder(placedOrder.getOrderId());
            checks.add(TestCheck.builder()
                    .name("Facade Simplifies Order Retrieval")
                    .pass(retrieved != null && retrieved.getOrderId().equals(placedOrder.getOrderId()))
                    .details("Facade successfully retrieved order")
                    .build());
        } else {
            checks.add(TestCheck.builder()
                    .name("Facade Simplifies Order Retrieval")
                    .pass(false)
                    .details("Order was not placed successfully")
                    .build());
        }
        
        boolean allPassed = checks.stream().allMatch(TestCheck::getPass);
        
        return PatternTestResponse.builder()
                .pattern("Facade")
                .status(allPassed ? "PASS" : "FAIL")
                .checks(checks)
                .build();
    }
}