package com.mohsindev.springbootenterprisepatterns.dto.audit;

import com.mohsindev.springbootenterprisepatterns.domain.model.OrderSnapshot;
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
public class OrderSnapshotResponse {
    
    private String id;
    private Long tenantId;
    private Long orderId;
    private Integer version;
    private Map<String, Object> state;
    private Map<String, Object> payload;
    private LocalDateTime at;
    
    public static OrderSnapshotResponse from(OrderSnapshot snapshot) {
        return OrderSnapshotResponse.builder()
                .id(snapshot.getId())
                .tenantId(snapshot.getTenantId())
                .orderId(snapshot.getOrderId())
                .version(snapshot.getVersion())
                .state(snapshot.getState())
                .payload(snapshot.getPayload())
                .at(snapshot.getAt())
                .build();
    }
}
