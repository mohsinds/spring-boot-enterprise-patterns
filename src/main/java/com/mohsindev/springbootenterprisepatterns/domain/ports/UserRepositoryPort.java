package com.mohsindev.springbootenterprisepatterns.domain.ports;

import com.mohsindev.springbootenterprisepatterns.domain.model.User;

import java.util.Optional;

/**
 * Port interface for User repository operations.
 */
public interface UserRepositoryPort {
    
    Optional<User> findById(Long id, Long tenantId);
    
    Optional<User> findByIdAndEnabled(Long id, Long tenantId, Boolean enabled);
}
