package com.mohsindev.springbootenterprisepatterns.services.observer;

/**
 * Handler interface for domain events.
 */
@FunctionalInterface
public interface EventHandler {
    /**
     * Handle a domain event.
     */
    void handle(DomainEvent event);
}