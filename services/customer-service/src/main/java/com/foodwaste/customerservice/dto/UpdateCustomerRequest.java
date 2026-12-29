package com.foodwaste.customerservice.dto;

import lombok.Data;

@Data
public class UpdateCustomerRequest {
    private String address;
    private String city;
    private String state;
    private String pincode;
}
