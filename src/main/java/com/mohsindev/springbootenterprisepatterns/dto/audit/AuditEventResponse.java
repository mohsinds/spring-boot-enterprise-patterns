package com.mohsindev.springbootenterprisepatterns.dto.audit;

import com.mohsindev.springbootenterprisepatterns.domain.model.AuditEvent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditEventResponse {
    
    private String id;
    private Long tenantId;
    private Long actorUserId;
    private String action;
    private String entityType;
    private String entityId;
    private Map<String, Object> before;
    private Map<String, Object> after;
    private LocalDateTime at;
    private String correlationId;
    private String ip;
    private String userAgent;
    
    public static AuditEventResponse from(AuditEvent event) {
        return AuditEventResponse.builder()
                .id(event.getId())
                .tenantId(event.getTenantId())
                .actorUserId(event.getActorUserId())
                .action(event.getAction())
                .entityType(event.getEntityType())
                .entityId(event.getEntityId())
                .before(event.getBefore())
                .after(event.getAfter())
                .at(event.getAt())
                .correlationId(event.getCorrelationId())
                .ip(event.getIp())
                .userAgent(event.getUserAgent())
                .build();
    }
}
