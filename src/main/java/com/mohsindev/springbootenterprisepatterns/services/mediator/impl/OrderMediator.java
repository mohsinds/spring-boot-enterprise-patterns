package com.mohsindev.springbootenterprisepatterns.services.mediator.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.OrderValidationHandler;
import com.mohsindev.springbootenterprisepatterns.services.chainofresponsibility.ValidationChainBuilder;
import com.mohsindev.springbootenterprisepatterns.services.mediator.IMediator;
import com.mohsindev.springbootenterprisepatterns.services.observer.DomainEvent;
import com.mohsindev.springbootenterprisepatterns.services.observer.EventBus;
import com.mohsindev.springbootenterprisepatterns.services.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Mediator implementation that coordinates order placement workflow.
 * 
 * USE CASE: Order Processing Workflow
 * - Coordinates validation, risk check, repository, and events
 * - Reduces coupling between components
 * - Centralizes workflow logic
 * - Simplifies component interactions
 * 
 * SOLID Principles:
 * - Single Responsibility: Coordinates workflow
 * - Dependency Inversion: Depends on abstractions
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderMediator implements IMediator {
    
    private final ValidationChainBuilder validationChainBuilder;
    private final OrderRepository orderRepository;
    private final EventBus eventBus;
    
    @Override
    public void placeOrder(Order order) {
        log.info("Mediator: Starting order placement workflow for order: {}", order.getOrderId());
        
        // Step 1: Validate order
        OrderValidationHandler validationChain = validationChainBuilder.buildChain();
        var validationResult = validationChain.handle(order);
        
        if (!validationResult.getIsValid()) {
            log.warn("Order validation failed: {}", validationResult.getErrors());
            order.setStatus(OrderStatus.REJECTED);
            orderRepository.save(order);
            return;
        }
        
        // Step 2: Save order
        order.setStatus(OrderStatus.PLACED);
        Order savedOrder = orderRepository.save(order);
        log.info("Order saved: {}", savedOrder.getOrderId());
        
        // Step 3: Publish domain event
        DomainEvent orderPlacedEvent = DomainEvent.create("OrderPlaced", savedOrder);
        eventBus.publish(orderPlacedEvent);
        log.info("OrderPlaced event published: {}", orderPlacedEvent.getEventId());
    }
    
    @Override
    public void cancelOrder(String orderId) {
        log.info("Mediator: Cancelling order: {}", orderId);
        
        orderRepository.findById(orderId).ifPresent(order -> {
            order.setStatus(OrderStatus.CANCELLED);
            orderRepository.save(order);
            
            DomainEvent orderCancelledEvent = DomainEvent.create("OrderCancelled", order);
            eventBus.publish(orderCancelledEvent);
            log.info("OrderCancelled event published: {}", orderCancelledEvent.getEventId());
        });
    }
}