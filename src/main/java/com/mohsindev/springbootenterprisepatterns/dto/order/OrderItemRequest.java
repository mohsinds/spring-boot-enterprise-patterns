package com.mohsindev.springbootenterprisepatterns.dto.order;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemRequest {
    
    @NotBlank(message = "order.item.sku.required")
    private String sku;
    
    @NotNull(message = "order.item.quantity.required")
    @Positive(message = "order.item.quantity.positive")
    private Integer quantity;
    
    @NotNull(message = "order.item.price.required")
    @Positive(message = "order.item.price.positive")
    private BigDecimal price;
}
