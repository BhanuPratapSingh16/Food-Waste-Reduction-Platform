package com.foodwaste.supplierservice.repository;

import com.foodwaste.supplierservice.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SupplierRepository extends JpaRepository<Supplier, UUID> {
    Optional<Supplier> findByUserId(UUID userId);

    List<Supplier> findAllByCity(String city);
}
