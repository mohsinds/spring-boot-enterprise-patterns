package com.mohsindev.springbootenterprisepatterns.dto.order;

import com.mohsindev.springbootenterprisepatterns.domain.model.OrderItem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemResponse {
    
    private Long id;
    private String sku;
    private Integer quantity;
    private BigDecimal price;
    
    public static OrderItemResponse from(OrderItem item) {
        return OrderItemResponse.builder()
                .id(item.getId())
                .sku(item.getSku())
                .quantity(item.getQuantity())
                .price(item.getPrice())
                .build();
    }
}
