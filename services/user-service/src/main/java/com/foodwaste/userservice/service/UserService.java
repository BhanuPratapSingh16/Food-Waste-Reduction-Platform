package com.foodwaste.userservice.service;

import com.foodwaste.userservice.dto.RegisterRequest;
import com.foodwaste.userservice.dto.RegisterResponse;
import com.foodwaste.userservice.entity.User;
import com.foodwaste.userservice.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


}
