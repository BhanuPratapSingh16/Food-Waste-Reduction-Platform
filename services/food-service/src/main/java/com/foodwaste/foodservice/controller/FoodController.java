package com.foodwaste.foodservice.controller;

import com.foodwaste.foodservice.dto.FoodRequest;
import com.foodwaste.foodservice.dto.FoodResponse;
import com.foodwaste.foodservice.service.FoodService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
