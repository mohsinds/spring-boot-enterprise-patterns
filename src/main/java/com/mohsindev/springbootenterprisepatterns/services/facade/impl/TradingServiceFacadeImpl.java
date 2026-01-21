package com.mohsindev.springbootenterprisepatterns.services.facade.impl;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.services.facade.TradingServiceFacade;
import com.mohsindev.springbootenterprisepatterns.services.mediator.IMediator;
import com.mohsindev.springbootenterprisepatterns.services.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Facade implementation that simplifies trading subsystem.
 * 
 * USE CASE: Simplified Trading API
 * - Hides complexity of validation, risk, repository, events
 * - Provides simple interface for clients
 * - Encapsulates subsystem complexity
 * - Reduces coupling between clients and subsystem
 * 
 * SOLID Principles:
 * - Single Responsibility: Provides simplified interface
 * - Facade Pattern: Hides subsystem complexity
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TradingServiceFacadeImpl implements TradingServiceFacade {
    
    private final IMediator orderMediator;
    private final OrderRepository orderRepository;
    
    @Override
    public Order placeOrder(Order order) {
        log.info("Facade: Placing order through simplified interface");
        // Facade delegates to mediator which coordinates all subsystems
        orderMediator.placeOrder(order);
        return order;
    }
    
    @Override
    public Order getOrder(String orderId) {
        log.info("Facade: Retrieving order: {}", orderId);
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
    }
}