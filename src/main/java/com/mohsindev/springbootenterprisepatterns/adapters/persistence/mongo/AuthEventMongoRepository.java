package com.mohsindev.springbootenterprisepatterns.adapters.persistence.mongo;

import com.mohsindev.springbootenterprisepatterns.domain.model.AuthEvent;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthEventMongoRepository extends MongoRepository<AuthEvent, String> {
    
    List<AuthEvent> findByTenantIdAndUserId(Long tenantId, Long userId);
}
