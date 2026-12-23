package com.foodwaste.userservice.dto;

import com.foodwaste.userservice.entity.UserRole;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private String name;
    private String email;
    private String phone;
    private UserRole role;
}
