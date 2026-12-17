package com.foodwaste.supplierservice.dto;

import com.foodwaste.supplierservice.entity.BusinessType;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank
    private String name;

    @NotBlank
    private BusinessType businessType;

    private String address;
    private String city;
    private String state;
    private String pincode;
}
