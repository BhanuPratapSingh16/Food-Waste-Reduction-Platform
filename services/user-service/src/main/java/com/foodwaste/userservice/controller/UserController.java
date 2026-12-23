package com.foodwaste.userservice.controller;

import com.foodwaste.userservice.dto.RegisterRequest;
import com.foodwaste.userservice.dto.RegisterResponse;
import com.foodwaste.userservice.dto.UserResponse;
import com.foodwaste.userservice.security.CustomUserDetails;
import com.foodwaste.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getMe(@AuthenticationPrincipal Jwt jwt){
        UUID userId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.ok(userService.getMe(userId));
    }
}
