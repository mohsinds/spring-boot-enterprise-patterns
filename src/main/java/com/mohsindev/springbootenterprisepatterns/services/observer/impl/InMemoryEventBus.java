package com.mohsindev.springbootenterprisepatterns.services.observer.impl;

import com.mohsindev.springbootenterprisepatterns.services.observer.DomainEvent;
import com.mohsindev.springbootenterprisepatterns.services.observer.EventBus;
import com.mohsindev.springbootenterprisepatterns.services.observer.EventHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory event bus implementation.
 * For production, use distributed message broker (Kafka, RabbitMQ).
 */
@Slf4j
@Component
public class InMemoryEventBus implements EventBus {
    
    private final Map<String, List<EventHandler>> handlers = new ConcurrentHashMap<>();
    
    @Override
    public void publish(DomainEvent event) {
        log.info("Publishing event: {} with ID: {}", event.getEventType(), event.getEventId());
        
        List<EventHandler> eventHandlers = handlers.getOrDefault(event.getEventType(), new ArrayList<>());
        for (EventHandler handler : eventHandlers) {
            try {
                handler.handle(event);
            } catch (Exception e) {
                log.error("Error handling event {}: {}", event.getEventType(), e.getMessage(), e);
            }
        }
    }
    
    @Override
    public void subscribe(String eventType, EventHandler handler) {
        handlers.computeIfAbsent(eventType, k -> new ArrayList<>()).add(handler);
        log.info("Subscribed handler to event type: {}", eventType);
    }
    
    @Override
    public List<EventHandler> getHandlers(String eventType) {
        return new ArrayList<>(handlers.getOrDefault(eventType, new ArrayList<>()));
    }
}