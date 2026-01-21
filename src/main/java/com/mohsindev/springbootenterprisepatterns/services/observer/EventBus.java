package com.mohsindev.springbootenterprisepatterns.services.observer;

import java.util.List;

/**
 * Event bus interface for pub-sub pattern.
 * Observer pattern: defines one-to-many dependency between objects.
 */
public interface EventBus {
    /**
     * Publish an event to all subscribers.
     */
    void publish(DomainEvent event);
    
    /**
     * Subscribe to events of a specific type.
     */
    void subscribe(String eventType, EventHandler handler);
    
    /**
     * Get all handlers for an event type.
     */
    List<EventHandler> getHandlers(String eventType);
}