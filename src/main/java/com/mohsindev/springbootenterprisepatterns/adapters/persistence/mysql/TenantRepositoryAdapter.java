package com.mohsindev.springbootenterprisepatterns.adapters.persistence.mysql;

import com.mohsindev.springbootenterprisepatterns.domain.model.Tenant;
import com.mohsindev.springbootenterprisepatterns.domain.ports.TenantRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TenantRepositoryAdapter implements TenantRepositoryPort {
    
    private final TenantJpaRepository jpaRepository;
    
    @Override
    public Optional<Tenant> findById(Long id) {
        return jpaRepository.findById(id);
    }
    
    @Override
    public Optional<Tenant> findByIdAndStatus(Long id, Tenant.TenantStatus status) {
        return jpaRepository.findByIdAndStatus(id, status);
    }
}
