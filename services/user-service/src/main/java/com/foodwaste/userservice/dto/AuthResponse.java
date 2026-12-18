package com.foodwaste.userservice.dto;

import lombok.Data;

@Data
public class AuthResponse {
    private String accessToken;
    private String tokenType;
}
