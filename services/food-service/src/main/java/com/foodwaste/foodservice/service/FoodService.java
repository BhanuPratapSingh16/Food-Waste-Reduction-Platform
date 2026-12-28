package com.foodwaste.foodservice.service;

import com.foodwaste.foodservice.client.SupplierClient;
import com.foodwaste.foodservice.dto.FoodRequest;
import com.foodwaste.foodservice.dto.FoodResponse;
import com.foodwaste.foodservice.dto.SupplierResponse;
import com.foodwaste.foodservice.dto.UpdateFoodStatusRequest;
import com.foodwaste.foodservice.entity.FoodItem;
import com.foodwaste.foodservice.event.FoodListedEvent;
import com.foodwaste.foodservice.event.KafkaProducerService;
import com.foodwaste.foodservice.repository.FoodItemRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class FoodService {
    private final FoodItemRepository foodItemRepository;
    private final SupplierClient supplierClient;
    private final KafkaProducerService kafkaProducerService;

    public FoodService(FoodItemRepository foodItemRepository, SupplierClient supplierClient, KafkaProducerService kafkaProducerService) {
        this.foodItemRepository = foodItemRepository;
        this.supplierClient = supplierClient;
        this.kafkaProducerService = kafkaProducerService;
    }

    @Transactional
    public FoodResponse addFoodItem(UUID supplierId, FoodRequest request){
        SupplierResponse response = supplierClient.getSupplier(supplierId);

        if(response == null){
            throw new RuntimeException("Supplier does not exist");
        }

        FoodItem foodItem = FoodItem.builder()
                .name(request.getName())
                .supplierId(supplierId)
                .description(request.getDescription())
                .quantity(request.getQuantity())
                .unit(request.getUnit())
                .price(request.getPrice())
                .preparedAt(request.getPreparedAt())
                .expiryAt(request.getExpiryAt())
                .status(request.getStatus())
                .supplierName(response.getName())
                .pickupAddress(response.getAddress())
                .pickupCity(response.getCity())
                .pickupState(response.getState())
                .pickupPincode(response.getPincode())
                .build();

        FoodItem savedItem = foodItemRepository.save(foodItem);

        FoodListedEvent event = FoodListedEvent.builder().
                id(foodItem.getId())
                .supplierId(foodItem.getSupplierId())
                .name(foodItem.getName())
                .description(foodItem.getDescription())
                .quantity(foodItem.getQuantity())
                .unit(foodItem.getUnit())
                .price(foodItem.getPrice())
                .preparedAt(foodItem.getPreparedAt())
                .expiryAt(foodItem.getExpiryAt())
                .status(foodItem.getStatus())
                .supplierName(foodItem.getSupplierName())
                .pickupAddress(foodItem.getPickupAddress())
                .pickupCity(foodItem.getPickupCity())
                .pickupState(foodItem.getPickupState())
                .pickupPincode(foodItem.getPickupPincode())
                .build();
        kafkaProducerService.publishFoodListed(event);

        return buildFoodResponse(savedItem);
    }

    public List<FoodResponse> getFoodItemsBySupplier(UUID supplierId) {
        List<FoodItem> foodItems = foodItemRepository.getFoodItemsBySupplierId(supplierId);
        return foodItems.stream().map(
                this::buildFoodResponse
        ).toList();
    }

    public FoodResponse getFoodItemBySupplierAndId(UUID supplierId, UUID id) {
        FoodItem foodItem = foodItemRepository.getFoodItemByIdAndSupplierId(id, supplierId).orElseThrow(() -> new RuntimeException("No such item exists!"));
        return buildFoodResponse(foodItem);

    }

    public FoodResponse updateFoodItemStatus(UUID supplierId, UUID id, UpdateFoodStatusRequest request) {
        FoodItem foodItem = foodItemRepository.getFoodItemByIdAndSupplierId(id, supplierId).orElseThrow(() -> new RuntimeException("No such item exists!"));
        foodItem.setStatus(request.getStatus());
        foodItemRepository.save(foodItem);
        return buildFoodResponse(foodItem);
    }

    private FoodResponse buildFoodResponse(FoodItem foodItem){
         return FoodResponse.builder().
                id(foodItem.getId())
                .supplierId(foodItem.getSupplierId())
                .name(foodItem.getName())
                .description(foodItem.getDescription())
                .quantity(foodItem.getQuantity())
                .unit(foodItem.getUnit())
                .price(foodItem.getPrice())
                .preparedAt(foodItem.getPreparedAt())
                .expiryAt(foodItem.getExpiryAt())
                .status(foodItem.getStatus())
                .supplierName(foodItem.getSupplierName())
                .pickupAddress(foodItem.getPickupAddress())
                .pickupCity(foodItem.getPickupCity())
                .pickupState(foodItem.getPickupState())
                .pickupPincode(foodItem.getPickupPincode())
                .build();
    }
}
