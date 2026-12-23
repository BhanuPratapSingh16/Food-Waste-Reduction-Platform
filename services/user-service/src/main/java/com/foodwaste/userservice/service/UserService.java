package com.foodwaste.userservice.service;

import com.foodwaste.userservice.dto.RegisterRequest;
import com.foodwaste.userservice.dto.RegisterResponse;
import com.foodwaste.userservice.dto.UserResponse;
import com.foodwaste.userservice.entity.User;
import com.foodwaste.userservice.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserResponse getMe(UUID userId){
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found!"));

        return UserResponse.builder()
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
    }

}
