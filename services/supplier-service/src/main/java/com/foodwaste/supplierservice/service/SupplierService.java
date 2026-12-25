package com.foodwaste.supplierservice.service;

import com.foodwaste.supplierservice.dto.UpdateProfileRequest;
import com.foodwaste.supplierservice.dto.SupplierByCityRequest;
import com.foodwaste.supplierservice.dto.SupplierResponse;
import com.foodwaste.supplierservice.entity.Supplier;
import com.foodwaste.supplierservice.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;

    @Autowired
    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public SupplierResponse updateProfile(UpdateProfileRequest request, UUID userId){
        Supplier supplier = supplierRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("User not registered"));

        supplier.setName(request.getName());
        supplier.setAddress(request.getAddress());
        supplier.setCity(request.getCity());
        supplier.setState(request.getState());
        supplier.setPincode(request.getPincode());
        supplier.setBusinessType(request.getBusinessType());

        Supplier savedSupplier = supplierRepository.save(supplier);

        return SupplierResponse.builder()
                .name(savedSupplier.getName())
                .address(savedSupplier.getAddress())
                .city(savedSupplier.getCity())
                .state(savedSupplier.getState())
                .pincode(savedSupplier.getPincode())
                .businessType(savedSupplier.getBusinessType())
                .build();
    }

    public SupplierResponse getSupplierById(UUID userId) {
        Supplier supplier = supplierRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("Supplier not found!"));
        return SupplierResponse.builder()
                .name(supplier.getName())
                .address(supplier.getAddress())
                .city(supplier.getCity())
                .state(supplier.getState())
                .pincode(supplier.getPincode())
                .businessType(supplier.getBusinessType())
                .build();
    }

    public List<SupplierResponse> findSuppliersByCity(SupplierByCityRequest request) {
        List<Supplier> suppliers = supplierRepository.findAllByCity(request.getCity());

        return suppliers.stream().map(
                supplier ->
                    SupplierResponse.builder()
                            .name(supplier.getName())
                            .address(supplier.getAddress())
                            .city(supplier.getCity())
                            .state(supplier.getState())
                            .pincode(supplier.getPincode())
                            .businessType(supplier.getBusinessType())
                            .build()
        ).toList();
    }

    public List<SupplierResponse> getAllSuppliers() {
        List<Supplier> suppliers = supplierRepository.findAll();

        return suppliers.stream().map(
                supplier ->
                        SupplierResponse.builder()
                                .name(supplier.getName())
                                .address(supplier.getAddress())
                                .city(supplier.getCity())
                                .state(supplier.getState())
                                .pincode(supplier.getPincode())
                                .businessType(supplier.getBusinessType())
                                .build()
        ).toList();
    }
}
