package com.foodwaste.orderservice.dto;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class OrderItemResponse {
    private UUID orderItemId;
    private UUID foodId;
    private String foodName;
    private BigDecimal price;
}
