package com.foodwaste.foodservice.repository;

import com.foodwaste.foodservice.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FoodItemRepository extends JpaRepository<FoodItem, UUID> {

    List<FoodItem> getFoodItemsBySupplierId(UUID supplierId);

    Optional<FoodItem> getFoodItemByIdAndSupplierId(UUID id, UUID supplierId);
}
