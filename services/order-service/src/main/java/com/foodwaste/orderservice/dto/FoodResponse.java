package com.foodwaste.orderservice.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class FoodResponse {
    private UUID id;
    private UUID supplierId;
    private String name;
    private BigDecimal price;
}
