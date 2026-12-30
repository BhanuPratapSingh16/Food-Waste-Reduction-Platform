package com.foodwaste.orderservice.controller;

import com.foodwaste.orderservice.dto.OrderItemRequest;
import com.foodwaste.orderservice.dto.OrderItemResponse;
import com.foodwaste.orderservice.dto.OrderRequest;
import com.foodwaste.orderservice.dto.OrderResponse;
import com.foodwaste.orderservice.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders/")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/create-order")
    public ResponseEntity<OrderResponse> createOrder(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody OrderRequest request){
        UUID customerId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(customerId, request));
    }
}
