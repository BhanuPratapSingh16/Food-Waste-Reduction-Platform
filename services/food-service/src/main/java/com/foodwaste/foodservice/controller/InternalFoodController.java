package com.foodwaste.foodservice.controller;

import com.foodwaste.foodservice.dto.FoodResponse;
import com.foodwaste.foodservice.service.FoodService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/internal/foods")
public class InternalFoodController {

    private final FoodService foodService;

    public InternalFoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodResponse> getFoodItemById(@PathVariable UUID id){
        return ResponseEntity.ok(foodService.getFoodItemById(id));
    }
}
