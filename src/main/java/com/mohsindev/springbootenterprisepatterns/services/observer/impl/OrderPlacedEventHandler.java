package com.mohsindev.springbootenterprisepatterns.services.observer.impl;

import com.mohsindev.springbootenterprisepatterns.services.observer.DomainEvent;
import com.mohsindev.springbootenterprisepatterns.services.observer.EventHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Event handler for OrderPlaced events.
 * 
 * USE CASE: Domain Events
 * - Notify multiple subscribers about order placement
 * - Trigger downstream processes (inventory, notifications, analytics)
 * - Decouple order service from notification/analytics services
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
public class OrderPlacedEventHandler implements EventHandler {
    
    @Override
    public void handle(DomainEvent event) {
        log.info("OrderPlacedEventHandler: Processing order placed event - {}", event.getEventId());
        // In production: Update inventory, send notifications, update analytics
    }
}