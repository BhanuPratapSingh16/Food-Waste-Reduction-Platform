package com.foodwaste.foodservice.dto;

import com.foodwaste.foodservice.entity.FoodItemStatus;
import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@Builder
public class FoodResponse {
    private UUID id;
    private UUID supplierId;
    private String name;
    private String description;
    private BigDecimal quantity;
    private String unit;
    private BigDecimal price;
    private Instant preparedAt;
    private Instant expiryAt;
    private FoodItemStatus status;
    private String supplierName;
    private String pickupAddress;
    private String pickupCity;
    private String pickupState;
    private String pickupPincode;
}
