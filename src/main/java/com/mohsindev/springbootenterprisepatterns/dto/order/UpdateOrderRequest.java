package com.mohsindev.springbootenterprisepatterns.dto.order;

import com.mohsindev.springbootenterprisepatterns.domain.model.OrderStatus;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateOrderRequest {
    
    private OrderStatus status;
    
    @Valid
    private List<OrderItemRequest> items;
}
