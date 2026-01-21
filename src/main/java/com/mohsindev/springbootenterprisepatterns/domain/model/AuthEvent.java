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
 * AuthEvent document - represents an authentication event in MongoDB.
 */
@Document(collection = "auth_events")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthEvent {
    
    @Id
    private String id;
    
    @Indexed
    private Long tenantId;
    
    @Indexed
    private Long userId;
    
    @Indexed
    private AuthEventType type;
    
    @Indexed
    private LocalDateTime at;
    
    private String ip;
    
    private Map<String, Object> meta;
    
    public enum AuthEventType {
        LOGIN_SUCCESS, LOGIN_FAIL, LOGOUT, TOKEN_REFRESH, TOKEN_EXPIRED
    }
}
