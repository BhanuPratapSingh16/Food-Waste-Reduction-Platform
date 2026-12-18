package com.foodwaste.userservice.controller;

import com.foodwaste.userservice.dto.RegisterRequest;
import com.foodwaste.userservice.dto.RegisterResponse;
import com.foodwaste.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


}
