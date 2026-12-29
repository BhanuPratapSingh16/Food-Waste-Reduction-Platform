package com.foodwaste.customerservice.controller;

import com.foodwaste.customerservice.dto.CustomerResponse;
import com.foodwaste.customerservice.dto.UpdateCustomerRequest;
import com.foodwaste.customerservice.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/customers/")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PatchMapping("/update")
    public ResponseEntity<CustomerResponse> updateMe(@AuthenticationPrincipal Jwt jwt, UpdateCustomerRequest request){
        UUID userId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.ok(customerService.updateMe(userId, request));
    }
}
