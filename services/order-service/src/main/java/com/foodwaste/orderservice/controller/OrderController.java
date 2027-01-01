package com.foodwaste.orderservice.controller;

import com.foodwaste.orderservice.dto.OrderRequest;
import com.foodwaste.orderservice.dto.OrderResponse;
import com.foodwaste.orderservice.entity.OrderStatus;
import com.foodwaste.orderservice.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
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

    @GetMapping("/customer")
    public ResponseEntity<List<OrderResponse>> getOrdersByCustomer(@AuthenticationPrincipal Jwt jwt){
        UUID customerId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getOrdersByCustomer(customerId));
    }

    @GetMapping("/supplier")
    public ResponseEntity<List<OrderResponse>> getOrdersBySupplier(@AuthenticationPrincipal Jwt jwt){
        UUID supplierId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getOrdersBySupplier(supplierId));
    }

    @GetMapping("/customer/{id}")
    public ResponseEntity<OrderResponse> getOrderByCustomer(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id){
        UUID customerId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getOrderByIdAndCustomerId(id, customerId));
    }

    @GetMapping("/supplier/{id}")
    public ResponseEntity<OrderResponse> getOrderBySupplier(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id){
        UUID supplierId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getOrderByIdAndSupplierId(id, supplierId));
    }

    @PatchMapping("/supplier/{id}")
    public ResponseEntity<OrderResponse> updateOrderStatusBySupplier(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id, @RequestBody OrderStatus status){
        UUID supplierId = UUID.fromString(jwt.getSubject());
        return ResponseEntity.ok(orderService.updateOrderStatusBySupplier(id, supplierId, status));

    }
}
