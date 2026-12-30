package com.foodwaste.orderservice.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class FoodResponse {
    private UUID foodId;
    private UUID supplierId;
    private String foodName;
    private BigDecimal price;
}
