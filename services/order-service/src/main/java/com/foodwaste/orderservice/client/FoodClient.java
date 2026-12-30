package com.foodwaste.orderservice.client;

import com.foodwaste.orderservice.dto.FoodResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class FoodClient {

    private final RestClient foodRestClient;

    public FoodResponse getFoodItem(UUID foodId){
        return foodRestClient.get()
                .uri("/api/internal/foods/{foodId}", foodId)
                .retrieve()
                .body(FoodResponse.class);
    }
}
