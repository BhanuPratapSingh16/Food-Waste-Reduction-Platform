package com.foodwaste.userservice.configuration;

import com.foodwaste.userservice.utils.RsaKeyUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.security.converter.RsaKeyConverters;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.io.InputStream;

@Configuration
public class JwtConfig {

    @Value("${jwt.issuer}")
    private String issuer;

    @Bean
    public RSAKey rsaKey() throws Exception{
        RSAPrivateKey privateKey = RsaKeyUtils.loadPrivateKey(new ClassPathResource("keys/private.pem"));
        RSAPublicKey publicKey = RsaKeyUtils.loadPublicKey(new ClassPathResource("keys/public.pem"));


        return new RSAKey.Builder(publicKey)
                .privateKey(privateKey)
                .build();
    }

    @Bean
    public JwtEncoder jwtEncoder(RSAKey rsaKey) {
        JWKSet jwkSet = new JWKSet(rsaKey);

        return new NimbusJwtEncoder(new ImmutableJWKSet<>(jwkSet));
    }

    @Bean
    public JwtDecoder jwtDecoder(RSAKey rsaKey) throws Exception {
        RSAPublicKey publicKey = rsaKey.toRSAPublicKey();
        NimbusJwtDecoder decoder = NimbusJwtDecoder
                .withPublicKey(publicKey)
                .signatureAlgorithm(SignatureAlgorithm.RS256)
                .build();

        decoder.setJwtValidator(JwtValidators.createDefaultWithIssuer(issuer));

        return decoder;
    }
}
