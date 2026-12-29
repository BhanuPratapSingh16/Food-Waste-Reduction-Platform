package com.foodwaste.customerservice.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class CustomerResponse {
    private UUID id;
    private String name;
    private String address;
    private String city;
    private String state;
    private String pincode;
}
