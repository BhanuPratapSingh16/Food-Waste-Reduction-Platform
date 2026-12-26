package com.foodwaste.foodservice.dto;

import com.foodwaste.foodservice.entity.FoodItemStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class FoodRequest {
    @NotBlank
    private String name;
    private String description;

    @NotNull
    private BigDecimal quantity;

    @NotNull
    private String unit;

    @NotNull
    private BigDecimal price;

    @NotNull
    private Instant preparedAt;

    @NotNull
    private Instant expiryAt;

    @NotNull
    private FoodItemStatus status;
}
