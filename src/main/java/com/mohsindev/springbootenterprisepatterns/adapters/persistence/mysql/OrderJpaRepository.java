package com.mohsindev.springbootenterprisepatterns.adapters.persistence.mysql;

import com.mohsindev.springbootenterprisepatterns.domain.model.Order;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * JPA Repository for Order entity.
 * This is the MySQL adapter implementation.
 */
@Repository
public interface OrderJpaRepository extends JpaRepository<Order, Long> {
    
    Optional<Order> findByIdAndTenantId(Long id, Long tenantId);
    
    List<Order> findByTenantId(Long tenantId);
    
    List<Order> findByTenantIdAndStatus(Long tenantId, OrderStatus status);
    
    @Query("SELECT o FROM Order o WHERE o.tenantId = :tenantId AND o.createdAt BETWEEN :from AND :to")
    List<Order> findByTenantIdAndDateRange(
            @Param("tenantId") Long tenantId,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );
}
