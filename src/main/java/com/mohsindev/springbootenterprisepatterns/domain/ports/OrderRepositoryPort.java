package com.mohsindev.springbootenterprisepatterns.domain.ports;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Port interface for Order repository operations.
 * Follows Hexagonal Architecture - defines the contract for order persistence.
 */
public interface OrderRepositoryPort {
    
    Order save(Order order);
    
    Optional<Order> findById(Long id, Long tenantId);
    
    List<Order> findByTenantId(Long tenantId);
    
    List<Order> findByTenantIdAndStatus(Long tenantId, OrderStatus status);
    
    List<Order> findByTenantIdAndDateRange(Long tenantId, LocalDateTime from, LocalDateTime to);
    
    void delete(Order order);
}
