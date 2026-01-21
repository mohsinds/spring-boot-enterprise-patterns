package com.mohsindev.springbootenterprisepatterns.domain.ports;

import com.mohsindev.springbootenterprisepatterns.domain.model.Tenant;

import java.util.Optional;

/**
 * Port interface for Tenant repository operations.
 */
public interface TenantRepositoryPort {
    
    Optional<Tenant> findById(Long id);
    
    Optional<Tenant> findByIdAndStatus(Long id, Tenant.TenantStatus status);
}
