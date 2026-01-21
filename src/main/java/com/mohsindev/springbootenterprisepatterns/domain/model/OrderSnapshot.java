package com.mohsindev.springbootenterprisepatterns.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * OrderSnapshot document - represents a snapshot of order state at a point in time.
 */
@Document(collection = "order_snapshots")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@CompoundIndex(name = "tenant_order_version_idx", def = "{'tenantId': 1, 'orderId': 1, 'version': 1}")
public class OrderSnapshot {
    
    @Id
    private String id;
    
    @Indexed
    private Long tenantId;
    
    @Indexed
    private Long orderId;
    
    @Indexed
    private Integer version;
    
    private Map<String, Object> state;
    
    private Map<String, Object> payload;
    
    @Indexed
    private LocalDateTime at;
}
