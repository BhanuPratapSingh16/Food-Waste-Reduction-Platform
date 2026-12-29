package com.foodwaste.userservice.service;

import com.foodwaste.userservice.dto.*;
import com.foodwaste.userservice.entity.RefreshToken;
import com.foodwaste.userservice.entity.User;
import com.foodwaste.userservice.event.KafkaProducerService;
import com.foodwaste.userservice.event.UserRegisteredEvent;
import com.foodwaste.userservice.repository.RefreshTokenRepository;
import com.foodwaste.userservice.repository.UserRepository;
import com.foodwaste.userservice.security.CustomUserDetails;
import com.foodwaste.userservice.security.JwtService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.HexFormat;
import java.util.UUID;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtDecoder jwtDecoder;
    private final KafkaProducerService kafkaProducerService;

    @Value("${jwt.refresh_token_expiration}")
    private Long refreshTokenExpiration;

    @Value("${jwt.access_token_expiration}")
    private Long accessTokenExpiration;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService, RefreshTokenRepository refreshTokenRepository, JwtDecoder jwtDecoder, KafkaProducerService kafkaProducerService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtDecoder = jwtDecoder;
        this.kafkaProducerService = kafkaProducerService;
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

        UserRegisteredEvent event = UserRegisteredEvent.builder()
                .userId(user.getId())
                .name(user.getName())
                .role(user.getRole().name())
                .build();
        kafkaProducerService.publishUserRegistered(event);

        return RegisterResponse.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .phone(savedUser.getPhone())
                .build();
    }

    @Transactional
    public AuthTokenResult login(LoginRequest request){
        String email = request.getEmail();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found with registered email!"));

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, request.getPassword()));
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();

        return issueTokens(customUserDetails, user);
    }

    @Transactional
    public AuthTokenResult refreshAccessToken(String refreshToken){
        Jwt jwt;
        try{
            jwt = jwtDecoder.decode(refreshToken);
        }
        catch (JwtException e){
            throw new IllegalArgumentException("Invalid or expired refresh token");
        }
        if(!"REFRESH".equals(jwt.getClaimAsString("tokenType"))){
            throw new IllegalArgumentException("Invalid refresh token");
        };
        String tokenHash = hashToken(refreshToken);
        RefreshToken storedToken = refreshTokenRepository.findByTokenHash(tokenHash).orElseThrow(() -> new IllegalArgumentException("Refresh token not found or revoked!"));

        if(storedToken.getRevokedAt() != null || storedToken.getExpiresAt().isBefore(Instant.now())){
            throw new IllegalArgumentException("Refresh token revoked or expired!");
        }

        UUID userId = UUID.fromString(jwt.getSubject());

        if(!storedToken.getUser().getId().equals(userId)){
            throw new IllegalArgumentException("Invalid refresh token");
        }

        User user =  userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found!"));

        storedToken.setRevokedAt(Instant.now());
        refreshTokenRepository.save(storedToken);

        CustomUserDetails customUserDetails = new CustomUserDetails(user);
        return issueTokens(customUserDetails, user);
    }

    private AuthTokenResult issueTokens(CustomUserDetails customUserDetails, User user){

        String accessToken = jwtService.generateAccessToken(customUserDetails);
        String refreshToken = jwtService.generateRefreshToken(customUserDetails);

        RefreshToken storedToken = new RefreshToken();
        Instant now = Instant.now();
        storedToken.setUser(user);
        storedToken.setTokenHash(hashToken(refreshToken));
        storedToken.setCreatedAt(now);
        storedToken.setExpiresAt(now.plusMillis(refreshTokenExpiration));
        refreshTokenRepository.save(storedToken);

        AuthResponse authResponse = AuthResponse.builder()
                .accessToken(accessToken)
                .accessTokenExpiration(now.plusMillis(accessTokenExpiration))
                .tokenType("bearer")
                .build();

        return new AuthTokenResult(authResponse, refreshToken);
    }

    private String hashToken(String refreshToken) {
        try{
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(refreshToken.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new RuntimeException("Unable to hash token");
        }
    }

}
