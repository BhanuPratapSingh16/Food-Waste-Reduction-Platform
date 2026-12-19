package com.foodwaste.userservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthTokenResult {
    private AuthResponse authResponse;
    private String refreshToken;
}
