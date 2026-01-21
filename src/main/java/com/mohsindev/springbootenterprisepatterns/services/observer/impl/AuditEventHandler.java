package com.mohsindev.springbootenterprisepatterns.services.observer.impl;

import com.mohsindev.springbootenterprisepatterns.services.observer.DomainEvent;
import com.mohsindev.springbootenterprisepatterns.services.observer.EventHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Event handler for audit logging.
 * 
 * USE CASE: Compliance and Audit
 * - Log all domain events for compliance (SOX, PCI-DSS)
 * - Maintain audit trail
 * - Support regulatory reporting
 * 
 * @author Enterprise Design Patterns Team
 */
@Slf4j
@Component
public class AuditEventHandler implements EventHandler {
    
    @Override
    public void handle(DomainEvent event) {
        log.info("AUDIT: Event {} of type {} occurred at {}", 
                event.getEventId(), 
                event.getEventType(), 
                event.getOccurredAt());
        // In production: Write to audit database, send to audit service
    }
}