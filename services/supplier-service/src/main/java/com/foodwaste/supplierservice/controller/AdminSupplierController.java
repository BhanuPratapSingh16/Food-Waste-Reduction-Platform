package com.foodwaste.supplierservice.controller;

import com.foodwaste.supplierservice.dto.SupplierByCityRequest;
import com.foodwaste.supplierservice.dto.SupplierResponse;
import com.foodwaste.supplierservice.service.SupplierService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers/admin")
public class AdminSupplierController {

    private final SupplierService supplierService;

    public AdminSupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping("/")
    public ResponseEntity<List<SupplierResponse>> getAllSuppliers(){
        return ResponseEntity.ok(supplierService.getAllSuppliers());
    }

    @PostMapping("/city")
    public ResponseEntity<List<SupplierResponse>> findSuppliersByCity(@RequestBody SupplierByCityRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(supplierService.findSuppliersByCity(request));
    }
}
