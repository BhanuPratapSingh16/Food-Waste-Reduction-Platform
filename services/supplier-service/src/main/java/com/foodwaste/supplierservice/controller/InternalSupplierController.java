package com.foodwaste.supplierservice.controller;

import com.foodwaste.supplierservice.dto.SupplierResponse;
import com.foodwaste.supplierservice.service.SupplierService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/internal/suppliers")
public class InternalSupplierController {

    private final SupplierService supplierService;

    public InternalSupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<SupplierResponse> getSupplierProfile(@PathVariable UUID userId){
        return ResponseEntity.ok(supplierService.getSupplierById(userId));
    }
}
