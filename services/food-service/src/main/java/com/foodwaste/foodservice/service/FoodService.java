package com.foodwaste.foodservice.service;

import com.foodwaste.foodservice.client.SupplierClient;
import com.foodwaste.foodservice.dto.FoodRequest;
import com.foodwaste.foodservice.dto.FoodResponse;
import com.foodwaste.foodservice.dto.SupplierResponse;
import com.foodwaste.foodservice.entity.FoodItem;
import com.foodwaste.foodservice.repository.FoodItemRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class FoodService {
    private final FoodItemRepository foodItemRepository;
    private final SupplierClient supplierClient;

    public FoodService(FoodItemRepository foodItemRepository, SupplierClient supplierClient) {
        this.foodItemRepository = foodItemRepository;
        this.supplierClient = supplierClient;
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

        return FoodResponse.builder().
                id(savedItem.getId())
                .supplierId(savedItem.getSupplierId())
                .name(savedItem.getName())
                .description(savedItem.getDescription())
                .quantity(savedItem.getQuantity())
                .unit(savedItem.getUnit())
                .price(savedItem.getPrice())
                .preparedAt(savedItem.getPreparedAt())
                .expiryAt(savedItem.getExpiryAt())
                .status(savedItem.getStatus())
                .supplierName(savedItem.getSupplierName())
                .pickupAddress(savedItem.getPickupAddress())
                .pickupCity(savedItem.getPickupCity())
                .pickupState(savedItem.getPickupState())
                .pickupPincode(savedItem.getPickupPincode())
                .build();
    }
}
