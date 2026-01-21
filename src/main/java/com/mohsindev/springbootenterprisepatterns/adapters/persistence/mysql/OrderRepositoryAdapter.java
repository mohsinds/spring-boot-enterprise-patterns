package com.mohsindev.springbootenterprisepatterns.adapters.persistence.mysql;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import com.mohsindev.springbootenterprisepatterns.domain.ports.OrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Adapter implementation for OrderRepositoryPort using JPA.
 * This is the MySQL persistence adapter.
 */
@Component
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepositoryPort {
    
    private final OrderJpaRepository jpaRepository;
    
    @Override
    public Order save(Order order) {
        return jpaRepository.save(order);
    }
    
    @Override
    public Optional<Order> findById(Long id, Long tenantId) {
        return jpaRepository.findByIdAndTenantId(id, tenantId);
    }
    
    @Override
    public List<Order> findByTenantId(Long tenantId) {
        return jpaRepository.findByTenantId(tenantId);
    }
    
    @Override
    public List<Order> findByTenantIdAndStatus(Long tenantId, OrderStatus status) {
        return jpaRepository.findByTenantIdAndStatus(tenantId, status);
    }
    
    @Override
    public List<Order> findByTenantIdAndDateRange(Long tenantId, LocalDateTime from, LocalDateTime to) {
        return jpaRepository.findByTenantIdAndDateRange(tenantId, from, to);
    }
    
    @Override
    public void delete(Order order) {
        jpaRepository.delete(order);
    }
}
