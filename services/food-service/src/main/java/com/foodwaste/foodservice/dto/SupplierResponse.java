package com.foodwaste.foodservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
public class SupplierResponse {
    private String name;
    private String address;
    private String city;
    private String state;
    private String pincode;
}
