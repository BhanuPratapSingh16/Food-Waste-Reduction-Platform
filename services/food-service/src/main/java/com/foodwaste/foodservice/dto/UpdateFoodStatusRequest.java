package com.foodwaste.foodservice.dto;

import com.foodwaste.foodservice.entity.FoodItemStatus;
import lombok.Data;

@Data
public class UpdateFoodStatusRequest {
    private FoodItemStatus status;
}
