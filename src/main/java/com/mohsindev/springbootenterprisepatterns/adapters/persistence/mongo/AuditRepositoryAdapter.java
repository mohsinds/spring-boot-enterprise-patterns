package com.mohsindev.springbootenterprisepatterns.adapters.persistence.mongo;

import com.mohsindev.springbootenterprisepatterns.domain.model.AuditEvent;
import com.mohsindev.springbootenterprisepatterns.domain.model.AuthEvent;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSnapshot;
import com.mohsindev.springbootenterprisepatterns.domain.ports.AuditRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Adapter implementation for AuditRepositoryPort using MongoDB.
 * This is the MongoDB persistence adapter.
 */
@Component
@RequiredArgsConstructor
public class AuditRepositoryAdapter implements AuditRepositoryPort {
    
    private final AuditEventMongoRepository auditEventRepository;
    private final AuthEventMongoRepository authEventRepository;
    private final OrderSnapshotMongoRepository orderSnapshotRepository;
    
    @Override
    public AuditEvent saveAuditEvent(AuditEvent event) {
        return auditEventRepository.save(event);
    }
    
    @Override
    public List<AuditEvent> findAuditEventsByEntity(Long tenantId, String entityType, String entityId) {
        return auditEventRepository.findByTenantIdAndEntityTypeAndEntityId(tenantId, entityType, entityId);
    }
    
    @Override
    public AuthEvent saveAuthEvent(AuthEvent event) {
        return authEventRepository.save(event);
    }
    
    @Override
    public List<AuthEvent> findAuthEventsByUserId(Long tenantId, Long userId) {
        return authEventRepository.findByTenantIdAndUserId(tenantId, userId);
    }
    
    @Override
    public OrderSnapshot saveOrderSnapshot(OrderSnapshot snapshot) {
        return orderSnapshotRepository.save(snapshot);
    }
    
    @Override
    public List<OrderSnapshot> findOrderSnapshotsByOrderId(Long tenantId, Long orderId) {
        return orderSnapshotRepository.findByTenantIdAndOrderIdOrderByVersionDesc(tenantId, orderId);
    }
}
