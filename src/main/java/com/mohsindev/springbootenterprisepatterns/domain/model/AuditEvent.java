package com.mohsindev.springbootenterprisepatterns.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * AuditEvent document - represents an audit log entry in MongoDB.
 */
@Document(collection = "audit_events")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditEvent {
    
    @Id
    private String id;
    
    @Indexed
    private Long tenantId;
    
    @Indexed
    private Long actorUserId;
    
    private String action;
    
    @Indexed
    private String entityType;
    
    @Indexed
    private String entityId;
    
    private Map<String, Object> before;
    
    private Map<String, Object> after;
    
    @Indexed
    private LocalDateTime at;
    
    @Indexed
    private String correlationId;
    
    private String ip;
    
    private String userAgent;
}
