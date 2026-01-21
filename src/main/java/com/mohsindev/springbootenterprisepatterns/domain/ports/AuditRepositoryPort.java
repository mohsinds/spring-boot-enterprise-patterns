package com.mohsindev.springbootenterprisepatterns.domain.ports;

import com.mohsindev.springbootenterprisepatterns.domain.model.AuditEvent;
import com.mohsindev.springbootenterprisepatterns.domain.model.AuthEvent;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSnapshot;

import java.util.List;

/**
 * Port interface for Audit repository operations.
 * Follows Hexagonal Architecture - defines the contract for audit persistence.
 */
public interface AuditRepositoryPort {
    
    // Audit Events
    AuditEvent saveAuditEvent(AuditEvent event);
    
    List<AuditEvent> findAuditEventsByEntity(Long tenantId, String entityType, String entityId);
    
    // Auth Events
    AuthEvent saveAuthEvent(AuthEvent event);
    
    List<AuthEvent> findAuthEventsByUserId(Long tenantId, Long userId);
    
    // Order Snapshots
    OrderSnapshot saveOrderSnapshot(OrderSnapshot snapshot);
    
    List<OrderSnapshot> findOrderSnapshotsByOrderId(Long tenantId, Long orderId);
}
