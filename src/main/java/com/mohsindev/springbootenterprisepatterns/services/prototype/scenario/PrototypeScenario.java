package com.mohsindev.springbootenterprisepatterns.services.prototype.scenario;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.TestCheck;
import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.prototype.CloneableOrder;
import com.mohsindev.springbootenterprisepatterns.services.prototype.impl.OrderPrototype;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scenario class for demonstrating and testing Prototype pattern.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PrototypeScenario {
    
    /**
     * Demo: Show prototype pattern with order cloning.
     */
    public PatternDemoResponse runDemo() {
        List<Map<String, Object>> results = new ArrayList<>();
        
        Order originalOrder = Order.builder()
                .orderId("ORD-001")
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(150.0)
                .status(OrderStatus.PLACED)
                .createdAt(LocalDateTime.now())
                .build();
        
        CloneableOrder prototype = new OrderPrototype(originalOrder);
        
        // Clone order
        Order clonedOrder = prototype.clone();
        results.add(Map.of(
                "action", "Clone Order",
                "original", originalOrder.getOrderId(),
                "clone", clonedOrder.getOrderId(),
                "description", "Order cloned with new ID"
        ));
        
        // Create snapshot
        Order snapshot = prototype.createSnapshot();
        results.add(Map.of(
                "action", "Create Snapshot",
                "original", originalOrder.getOrderId(),
                "snapshot", snapshot.getOrderId(),
                "description", "Order snapshot created for audit"
        ));
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("useCase", "Order Snapshots and Backtesting");
        metadata.put("benefits", List.of(
                "Deep copying",
                "State preservation",
                "Template-based creation",
                "Audit trail support"
        ));
        
        return PatternDemoResponse.builder()
                .pattern("Prototype")
                .description("Creates objects by cloning existing instances")
                .result(results)
                .metadata(metadata)
                .build();
    }
    
    /**
     * Test: Verify prototype pattern behavior.
     */
    public PatternTestResponse runTest() {
        List<TestCheck> checks = new ArrayList<>();
        
        Order original = Order.builder()
                .orderId("TEST-001")
                .accountId("ACC-001")
                .symbol("TEST")
                .side(OrderSide.BUY)
                .quantity(10.0)
                .price(100.0)
                .status(OrderStatus.PLACED)
                .createdAt(LocalDateTime.now())
                .build();
        
        CloneableOrder prototype = new OrderPrototype(original);
        
        // Test 1: Clone creates new instance
        Order clone = prototype.clone();
        checks.add(TestCheck.builder()
                .name("Clone Creates New Instance")
                .pass(!clone.getOrderId().equals(original.getOrderId()) && 
                      clone.getAccountId().equals(original.getAccountId()))
                .details("Clone has new ID but same data")
                .build());
        
        // Test 2: Snapshot preserves original ID reference
        Order snapshot = prototype.createSnapshot();
        checks.add(TestCheck.builder()
                .name("Snapshot Created")
                .pass(snapshot.getOrderId().contains("SNAPSHOT") && 
                      snapshot.getAccountId().equals(original.getAccountId()))
                .details("Snapshot created with audit trail")
                .build());
        
        // Test 3: Deep copy independence
        clone.setQuantity(200.0);
        checks.add(TestCheck.builder()
                .name("Deep Copy Independence")
                .pass(!clone.getQuantity().equals(original.getQuantity()))
                .details("Clone modifications don't affect original")
                .build());
        
        boolean allPassed = checks.stream().allMatch(TestCheck::getPass);
        
        return PatternTestResponse.builder()
                .pattern("Prototype")
                .status(allPassed ? "PASS" : "FAIL")
                .checks(checks)
                .build();
    }
}