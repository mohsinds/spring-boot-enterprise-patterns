package com.mohsindev.springbootenterprisepatterns.adapters.persistence.mysql;

import com.mohsindev.springbootenterprisepatterns.domain.model.User;
import com.mohsindev.springbootenterprisepatterns.domain.ports.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepositoryPort {
    
    private final UserJpaRepository jpaRepository;
    
    @Override
    public Optional<User> findById(Long id, Long tenantId) {
        return jpaRepository.findByIdAndTenantId(id, tenantId);
    }
    
    @Override
    public Optional<User> findByIdAndEnabled(Long id, Long tenantId, Boolean enabled) {
        return jpaRepository.findByIdAndTenantIdAndEnabled(id, tenantId, enabled);
    }
}
