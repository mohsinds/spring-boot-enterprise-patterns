package com.mohsindev.springbootenterprisepatterns.adapters.persistence.mongo;

import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSnapshot;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderSnapshotMongoRepository extends MongoRepository<OrderSnapshot, String> {
    
    List<OrderSnapshot> findByTenantIdAndOrderIdOrderByVersionDesc(Long tenantId, Long orderId);
}
