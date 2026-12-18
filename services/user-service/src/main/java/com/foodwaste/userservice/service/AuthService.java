package com.foodwaste.userservice.service;

import com.foodwaste.userservice.dto.RegisterRequest;
import com.foodwaste.userservice.dto.RegisterResponse;
import com.foodwaste.userservice.entity.User;
import com.foodwaste.userservice.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request){
        if(userRepository.existsByPhone(request.getPhone())){
            throw new RuntimeException("User already registered with given mobile number");
        }
        if(userRepository.existsByEmail(request.getPhone())){
            throw new RuntimeException("User already registered with given email");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .role(request.getRole())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        User savedUser = userRepository.save(user);

        return RegisterResponse.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .phone(savedUser.getPhone())
                .build();
    }

    @Transactional
    public
}
