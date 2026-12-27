package com.foodwaste.foodservice.controller;

import com.foodwaste.foodservice.dto.FoodRequest;
import com.foodwaste.foodservice.dto.FoodResponse;
import com.foodwaste.foodservice.dto.UpdateFoodStatusRequest;
import com.foodwaste.foodservice.service.FoodService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/foods/")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @PostMapping("/add")
    public ResponseEntity<FoodResponse> createFoodItem(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody FoodRequest request){
        UUID supplierId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.status(HttpStatus.CREATED).body(foodService.addFoodItem(supplierId, request));
    }

    @GetMapping("/my-listings")
    public ResponseEntity<List<FoodResponse>> getFoodItemsBySupplier(@AuthenticationPrincipal Jwt jwt){
        UUID supplierId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.ok(foodService.getFoodItemsBySupplier(supplierId));
    }

    @GetMapping("/my-listings/{id}")
    public ResponseEntity<FoodResponse> getFoodItemBySupplierAndId(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id){
        UUID supplierId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.ok(foodService.getFoodItemBySupplierAndId(supplierId, id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<FoodResponse> updateFoodItemStatus(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id, UpdateFoodStatusRequest request){
        UUID supplierId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.ok(foodService.updateFoodItemStatus(supplierId, id, request));
    }
}
