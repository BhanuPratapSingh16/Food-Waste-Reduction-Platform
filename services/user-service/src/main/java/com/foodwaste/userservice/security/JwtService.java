package com.foodwaste.userservice.security;

import com.foodwaste.userservice.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class JwtService {

    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;

    @Value("${jwt.access_token_expiration}")
    private Long accessTokenExpiration;

    @Value("${jwt.refresh_token_expiration}")
    private Long refreshTokenExpiration;

    @Value("${jwt.issuer}")
    private String issuer;

    public JwtService(JwtEncoder jwtEncoder, JwtDecoder jwtDecoder) {
        this.jwtEncoder = jwtEncoder;
        this.jwtDecoder = jwtDecoder;
    }

    public String generateAccessToken(CustomUserDetails userDetails){
        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(issuer)
                .issuedAt(now)
                .expiresAt(now.plusMillis(accessTokenExpiration))
                .subject(userDetails.getId().toString())
                .claim("email", userDetails.getUsername())
                .claim("role", userDetails.getRole())
                .claim("token_type", "ACCESS")
                .build();
        return encodeToken(claims);
    }

    public String generateRefreshToken(CustomUserDetails userDetails) {

        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(issuer)
                .issuedAt(now)
                .expiresAt(now.plusMillis(refreshTokenExpiration))
                .subject(userDetails.getId().toString())
                .claim("token_type", "REFRESH")
                .build();

        return encodeToken(claims);
    }

    public String generateNewAccessToken(String refreshToken){
        Jwt jwt = jwtDecoder.decode(refreshToken);
        String tokenType = jwt.getClaimAsString("token_type");

        if(!"REFRESH".equals(tokenType)){
            throw new RuntimeException("Invalid refresh token!");
        }

        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(issuer)
                .issuedAt(now)
                .expiresAt(now.plusMillis(accessTokenExpiration))
                .subject(jwt.getSubject())
                .claim("email",  jwt.getClaimAsString("email"))
                .claim("role", jwt.getClaimAsString("role"))
                .claim("token_type", "ACCESS")
                .build();

        return encodeToken(claims);
    }

    private String encodeToken(JwtClaimsSet claims){
        JwsHeader header = JwsHeader.with(SignatureAlgorithm.RS256).build();

        return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }

}
