package com.mohsindev.springbootenterprisepatterns.services.repository.scenario;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.TestCheck;
import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scenario class for demonstrating and testing Repository pattern.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RepositoryScenario {
    
    private final OrderRepository orderRepository;
    
    /**
     * Demo: Show repository pattern with data access abstraction.
     */
    public PatternDemoResponse runDemo() {
        List<Map<String, Object>> results = new ArrayList<>();
        
        // Create and save order
        Order order = Order.builder()
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(150.0)
                .status(OrderStatus.PLACED)
                .createdAt(LocalDateTime.now())
                .build();
        
        Order savedOrder = orderRepository.save(order);
        results.add(Map.of(
                "action", "Save Order",
                "order", savedOrder,
                "description", "Order saved via repository abstraction"
        ));
        
        // Retrieve order
        var retrievedOrder = orderRepository.findById(savedOrder.getOrderId());
        results.add(Map.of(
                "action", "Find Order by ID",
                "order", retrievedOrder.orElse(null),
                "description", "Order retrieved via repository abstraction"
        ));
        
        // Find by account
        List<Order> accountOrders = orderRepository.findByAccountId("ACC-001");
        results.add(Map.of(
                "action", "Find Orders by Account",
                "count", accountOrders.size(),
                "description", "Orders retrieved by account ID"
        ));
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("useCase", "Data Access Abstraction");
        metadata.put("benefits", List.of(
                "Abstraction of data access",
                "Easy to swap implementations",
                "Testable with in-memory repository",
                "Follows Dependency Inversion Principle"
        ));
        
        return PatternDemoResponse.builder()
                .pattern("Repository")
                .description("Abstracts data access layer and provides collection-like interface")
                .result(results)
                .metadata(metadata)
                .build();
    }
    
    /**
     * Test: Verify repository pattern behavior.
     */
    public PatternTestResponse runTest() {
        List<TestCheck> checks = new ArrayList<>();
        
        Order order = Order.builder()
                .accountId("TEST-ACC")
                .symbol("TEST")
                .side(OrderSide.BUY)
                .quantity(10.0)
                .price(100.0)
                .status(OrderStatus.PLACED)
                .createdAt(LocalDateTime.now())
                .build();
        
        // Test 1: Save and retrieve
        Order saved = orderRepository.save(order);
        var retrieved = orderRepository.findById(saved.getOrderId());
        
        checks.add(TestCheck.builder()
                .name("Save and Retrieve")
                .pass(retrieved.isPresent() && retrieved.get().getOrderId().equals(saved.getOrderId()))
                .details("Order successfully saved and retrieved")
                .build());
        
        // Test 2: Find by account
        List<Order> accountOrders = orderRepository.findByAccountId("TEST-ACC");
        checks.add(TestCheck.builder()
                .name("Find by Account")
                .pass(accountOrders.size() > 0)
                .details("Orders found by account ID")
                .build());
        
        // Test 3: Delete
        orderRepository.delete(saved.getOrderId());
        var deleted = orderRepository.findById(saved.getOrderId());
        checks.add(TestCheck.builder()
                .name("Delete Order")
                .pass(deleted.isEmpty())
                .details("Order successfully deleted")
                .build());
        
        boolean allPassed = checks.stream().allMatch(TestCheck::getPass);
        
        return PatternTestResponse.builder()
                .pattern("Repository")
                .status(allPassed ? "PASS" : "FAIL")
                .checks(checks)
                .build();
    }
}