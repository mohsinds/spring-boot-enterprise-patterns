package com.mohsindev.springbootenterprisepatterns.adapters.persistence.mysql;

import com.mohsindev.springbootenterprisepatterns.domain.model.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TenantJpaRepository extends JpaRepository<Tenant, Long> {
    
    Optional<Tenant> findByIdAndStatus(Long id, Tenant.TenantStatus status);
}
