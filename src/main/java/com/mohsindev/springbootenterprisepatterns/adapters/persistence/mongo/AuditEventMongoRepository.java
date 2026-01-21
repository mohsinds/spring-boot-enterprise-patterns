package com.mohsindev.springbootenterprisepatterns.adapters.persistence.mongo;

import com.mohsindev.springbootenterprisepatterns.domain.model.AuditEvent;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditEventMongoRepository extends MongoRepository<AuditEvent, String> {
    
    List<AuditEvent> findByTenantIdAndEntityTypeAndEntityId(Long tenantId, String entityType, String entityId);
}
