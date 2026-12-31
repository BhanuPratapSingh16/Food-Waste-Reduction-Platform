package com.foodwaste.orderservice.service;

import com.foodwaste.orderservice.client.FoodClient;
import com.foodwaste.orderservice.dto.*;
import com.foodwaste.orderservice.entity.Order;
import com.foodwaste.orderservice.entity.OrderItem;
import com.foodwaste.orderservice.entity.OrderStatus;
import com.foodwaste.orderservice.repository.OrderItemRepository;
import com.foodwaste.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final FoodClient foodClient;
    private final OrderItemRepository orderItemRepository;
    private final OrderRepository orderRepository;

    public OrderService(FoodClient foodClient, OrderItemRepository orderItemRepository, OrderRepository orderRepository) {
        this.foodClient = foodClient;
        this.orderItemRepository = orderItemRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderResponse createOrder(UUID customerId, OrderRequest request){
        Order order = new Order();

        List<OrderItemRequest> orderItemRequests = request.getItems();
        if(orderItemRequests == null || orderItemRequests.isEmpty()){
            throw new RuntimeException("No item selected!");
        }

        List<OrderItem> orderItems = new ArrayList<>();

        BigDecimal totalAmount = BigDecimal.ZERO;
        UUID supplierId = null;

        for(OrderItemRequest orderItemRequest:orderItemRequests){
            FoodResponse response = foodClient.getFoodItem(orderItemRequest.getFoodId());

            if(supplierId == null){
                supplierId = response.getSupplierId();
            }

            if(!supplierId.equals(response.getSupplierId())){
                throw new RuntimeException("Supplier not same");
            }
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .foodId(orderItemRequest.getFoodId())
                    .foodName(response.getName())
                    .price(response.getPrice())
                    .build();
            orderItems.add(orderItem);

            totalAmount = totalAmount.add(response.getPrice());
        }
        order.setCustomerId(customerId);
        order.setSupplierId(supplierId);
        order.setOrderItems(orderItems);
        order.setTotalAmount(totalAmount);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setCreatedAt(Instant.now());

        Order savedOrder = orderRepository.save(order);

        List<OrderItemResponse> orderItemResponse = savedOrder.getOrderItems().stream()
                .map(orderItem -> OrderItemResponse.builder()
                        .orderItemId(orderItem.getOrderItemId())
                        .foodId(orderItem.getFoodId())
                        .foodName(orderItem.getFoodName())
                        .price(orderItem.getPrice())
                        .build()
                ).toList();

        return OrderResponse.builder()
                .orderId(savedOrder.getId())
                .supplierId(savedOrder.getSupplierId())
                .customerId(savedOrder.getCustomerId())
                .orderItems(orderItemResponse)
                .amount(savedOrder.getTotalAmount())
                .status(savedOrder.getStatus())
                .createdAt(savedOrder.getCreatedAt())
                .build();
    }
}
