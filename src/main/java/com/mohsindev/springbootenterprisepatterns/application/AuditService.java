package com.mohsindev.springbootenterprisepatterns.application;

import com.mohsindev.springbootenterprisepatterns.domain.model.AuditEvent;
import com.mohsindev.springbootenterprisepatterns.domain.model.AuthEvent;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSnapshot;
import com.mohsindev.springbootenterprisepatterns.domain.ports.AuditRepositoryPort;
import com.mohsindev.springbootenterprisepatterns.domain.ports.TokenClaimsPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Application service for Audit operations.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class AuditService {
    
    private final AuditRepositoryPort auditRepository;
    private final TokenClaimsPort tokenClaims;
    
    /**
     * Get audit events for a specific entity.
     */
    public List<AuditEvent> getAuditEvents(String entityType, String entityId) {
        Long tenantId = tokenClaims.getTenantId()
                .orElseThrow(() -> new IllegalStateException("Tenant ID not found in token"));
        
        return auditRepository.findAuditEventsByEntity(tenantId, entityType, entityId);
    }
    
    /**
     * Get auth events for a user.
     */
    public List<AuthEvent> getAuthEvents(Long userId) {
        Long tenantId = tokenClaims.getTenantId()
                .orElseThrow(() -> new IllegalStateException("Tenant ID not found in token"));
        
        return auditRepository.findAuthEventsByUserId(tenantId, userId);
    }
    
    /**
     * Get order snapshots.
     */
    public List<OrderSnapshot> getOrderSnapshots(Long orderId) {
        Long tenantId = tokenClaims.getTenantId()
                .orElseThrow(() -> new IllegalStateException("Tenant ID not found in token"));
        
        return auditRepository.findOrderSnapshotsByOrderId(tenantId, orderId);
    }
}
