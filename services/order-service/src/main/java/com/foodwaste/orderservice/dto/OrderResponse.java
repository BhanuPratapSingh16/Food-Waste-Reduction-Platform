package com.foodwaste.orderservice.dto;

import com.foodwaste.orderservice.entity.OrderStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class OrderResponse {
    private UUID orderId;
    private UUID supplierId;
    private UUID customerId;
    private List<OrderItemResponse> orderItems;
    private BigDecimal amount;
    private OrderStatus status;
    private Instant createdAt;
}
