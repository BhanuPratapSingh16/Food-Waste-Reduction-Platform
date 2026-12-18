package com.foodwaste.userservice.dto;

import com.foodwaste.userservice.entity.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "Name cannot be empty!")
    private String name;

    @NotBlank(message = "Email cannot be empty!")
    @Email
    private String email;

    @NotBlank(message = "Password cannot be empty!")
    @Size(min = 8)
    private String password;

    @NotBlank(message = "Phone number cannot be empty!")
    private String phone;


    private UserRole role;
}
