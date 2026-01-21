package com.mohsindev.springbootenterprisepatterns.config;

import com.mohsindev.springbootenterprisepatterns.domain.model.AuditEvent;
import com.mohsindev.springbootenterprisepatterns.domain.model.AuthEvent;
import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSnapshot;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.Index;
import org.springframework.data.mongodb.core.index.IndexOperations;

import jakarta.annotation.PostConstruct;

/**
 * Configuration for MongoDB indexes.
 * Creates indexes for better query performance.
 */
@Configuration
@Slf4j
public class MongoIndexConfig {
    
    private final MongoTemplate mongoTemplate;
    
    public MongoIndexConfig(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }
    
    @PostConstruct
    public void createIndexes() {
        try {
            // Audit Events indexes
            IndexOperations auditIndexOps = mongoTemplate.indexOps(AuditEvent.class);
            auditIndexOps.ensureIndex(new Index().on("tenantId", org.springframework.data.domain.Sort.Direction.ASC));
            auditIndexOps.ensureIndex(new Index().on("entityType", org.springframework.data.domain.Sort.Direction.ASC)
                    .on("entityId", org.springframework.data.domain.Sort.Direction.ASC));
            auditIndexOps.ensureIndex(new Index().on("at", org.springframework.data.domain.Sort.Direction.DESC));
            auditIndexOps.ensureIndex(new Index().on("correlationId", org.springframework.data.domain.Sort.Direction.ASC));
            
            // Auth Events indexes
            IndexOperations authIndexOps = mongoTemplate.indexOps(AuthEvent.class);
            authIndexOps.ensureIndex(new Index().on("tenantId", org.springframework.data.domain.Sort.Direction.ASC)
                    .on("userId", org.springframework.data.domain.Sort.Direction.ASC));
            authIndexOps.ensureIndex(new Index().on("at", org.springframework.data.domain.Sort.Direction.DESC));
            
            // Order Snapshots indexes (compound index already defined in entity)
            IndexOperations snapshotIndexOps = mongoTemplate.indexOps(OrderSnapshot.class);
            snapshotIndexOps.ensureIndex(new Index().on("tenantId", org.springframework.data.domain.Sort.Direction.ASC)
                    .on("orderId", org.springframework.data.domain.Sort.Direction.ASC)
                    .on("version", org.springframework.data.domain.Sort.Direction.DESC));
            
            log.info("MongoDB indexes created successfully");
        } catch (Exception e) {
            log.warn("Failed to create MongoDB indexes: {}", e.getMessage());
        }
    }
}
