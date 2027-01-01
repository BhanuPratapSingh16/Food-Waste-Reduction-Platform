package com.foodwaste.orderservice.repository;

import com.foodwaste.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface
OrderRepository extends JpaRepository<Order, UUID> {
    List<Order> findByCustomerIdOrderByCreatedAtDesc(UUID customerId);

    List<Order> findBySupplierIdOrderByCreatedAtDesc(UUID supplierId);

    Optional<Order> findByIdAndCustomerId(UUID id, UUID customerId);

    Optional<Order> findByIdAndSupplierId(UUID id, UUID supplierId);

}
