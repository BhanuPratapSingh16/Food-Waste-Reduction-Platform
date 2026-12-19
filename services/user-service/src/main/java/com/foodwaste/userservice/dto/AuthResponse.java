package com.foodwaste.userservice.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class AuthResponse {
    private String accessToken;
    private String tokenType;
    private Instant accessTokenExpiration;
}
