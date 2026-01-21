package com.mohsindev.springbootenterprisepatterns.adapters.persistence.mysql;

import com.mohsindev.springbootenterprisepatterns.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserJpaRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByIdAndTenantId(Long id, Long tenantId);
    
    Optional<User> findByIdAndTenantIdAndEnabled(Long id, Long tenantId, Boolean enabled);
}
