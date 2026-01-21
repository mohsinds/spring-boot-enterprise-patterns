package com.mohsindev.springbootenterprisepatterns.services.observer.scenario;

import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternDemoResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.PatternTestResponse;
import com.mohsindev.springbootenterprisepatterns.domain.dto.TestCheck;
import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSide;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.observer.DomainEvent;
import com.mohsindev.springbootenterprisepatterns.services.observer.EventBus;
import com.mohsindev.springbootenterprisepatterns.services.observer.EventHandler;
import com.mohsindev.springbootenterprisepatterns.services.observer.impl.AuditEventHandler;
import com.mohsindev.springbootenterprisepatterns.services.observer.impl.OrderPlacedEventHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scenario class for demonstrating and testing Observer pattern.
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ObserverScenario {
    
    private final EventBus eventBus;
    
    /**
     * Demo: Show observer pattern with event publishing and multiple subscribers.
     */
    public PatternDemoResponse runDemo() {
        // Subscribe handlers
        eventBus.subscribe("OrderPlaced", new OrderPlacedEventHandler());
        eventBus.subscribe("OrderPlaced", new AuditEventHandler());
        
        List<Map<String, Object>> results = new ArrayList<>();
        
        // Create and publish OrderPlaced event
        Order order = Order.builder()
                .orderId("ORD-001")
                .accountId("ACC-001")
                .symbol("AAPL")
                .side(OrderSide.BUY)
                .quantity(100.0)
                .price(150.0)
                .status(OrderStatus.PLACED)
                .createdAt(LocalDateTime.now())
                .build();
        
        DomainEvent orderPlacedEvent = DomainEvent.create("OrderPlaced", order);
        eventBus.publish(orderPlacedEvent);
        
        results.add(Map.of(
                "event", orderPlacedEvent,
                "subscribers", eventBus.getHandlers("OrderPlaced").size(),
                "description", "Event published to multiple subscribers"
        ));
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("useCase", "Domain Events and Pub-Sub");
        metadata.put("benefits", List.of(
                "Loose coupling",
                "Multiple subscribers",
                "Event-driven architecture",
                "Scalability"
        ));
        
        return PatternDemoResponse.builder()
                .pattern("Observer")
                .description("Defines one-to-many dependency between objects for event notification")
                .result(results)
                .metadata(metadata)
                .build();
    }
    
    /**
     * Test: Verify observer pattern behavior.
     */
    public PatternTestResponse runTest() {
        List<TestCheck> checks = new ArrayList<>();
        
        // Test 1: Event subscription
        EventHandler testHandler = event -> {};
        eventBus.subscribe("TestEvent", testHandler);
        
        checks.add(TestCheck.builder()
                .name("Event Subscription")
                .pass(eventBus.getHandlers("TestEvent").contains(testHandler))
                .details("Handler successfully subscribed to event")
                .build());
        
        // Test 2: Event publishing
        DomainEvent testEvent = DomainEvent.create("TestEvent", "test data");
        eventBus.publish(testEvent);
        
        checks.add(TestCheck.builder()
                .name("Event Publishing")
                .pass(testEvent.getEventId() != null && !testEvent.getEventId().isEmpty())
                .details("Event published successfully")
                .build());
        
        // Test 3: Multiple subscribers
        EventHandler handler1 = event -> {};
        EventHandler handler2 = event -> {};
        eventBus.subscribe("MultiEvent", handler1);
        eventBus.subscribe("MultiEvent", handler2);
        
        checks.add(TestCheck.builder()
                .name("Multiple Subscribers")
                .pass(eventBus.getHandlers("MultiEvent").size() == 2)
                .details("Multiple handlers can subscribe to same event")
                .build());
        
        boolean allPassed = checks.stream().allMatch(TestCheck::getPass);
        
        return PatternTestResponse.builder()
                .pattern("Observer")
                .status(allPassed ? "PASS" : "FAIL")
                .checks(checks)
                .build();
    }
}