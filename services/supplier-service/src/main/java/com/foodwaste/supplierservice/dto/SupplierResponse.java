package com.foodwaste.supplierservice.dto;

import com.foodwaste.supplierservice.entity.BusinessType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SupplierResponse {
    private String name;
    private BusinessType businessType;
    private String address;
    private String city;
    private String state;
    private String pincode;
}
