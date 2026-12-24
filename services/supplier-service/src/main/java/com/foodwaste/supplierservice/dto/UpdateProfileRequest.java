package com.foodwaste.supplierservice.dto;

import com.foodwaste.supplierservice.entity.BusinessType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateProfileRequest {
    @NotBlank
    private String name;

    @NotNull
    private BusinessType businessType;

    private String address;
    private String city;
    private String state;
    private String pincode;
}
