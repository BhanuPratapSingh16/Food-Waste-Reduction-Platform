package com.foodwaste.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequest {
    @NotBlank(message = "Please enter valid email!")
    @Email
    private String email;

    @NotBlank(message = "Password cannot be empty")
    @Size(min = 8)
    private String password;
}
