package com.foodwaste.supplierservice.controller;

import com.foodwaste.supplierservice.dto.UpdateProfileRequest;
import com.foodwaste.supplierservice.dto.SupplierByCityRequest;
import com.foodwaste.supplierservice.dto.SupplierResponse;
import com.foodwaste.supplierservice.service.SupplierService;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @PostMapping("/register")
    public ResponseEntity<SupplierResponse> register(@Valid @RequestBody UpdateProfileRequest request, @AuthenticationPrincipal Jwt jwt){
        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.status(HttpStatus.CREATED).body(supplierService.register(request, userId));
    }

    @GetMapping("/")
    public ResponseEntity<SupplierResponse> getSupplierById(@AuthenticationPrincipal Jwt jwt){
        UUID userId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.status(HttpStatus.OK).body(supplierService.getSupplierById(userId));
    }

    @PostMapping("/city")
    public ResponseEntity<List<SupplierResponse>> findSuppliersByCity(@RequestBody SupplierByCityRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(supplierService.findSuppliersByCity(request));
    }
}
