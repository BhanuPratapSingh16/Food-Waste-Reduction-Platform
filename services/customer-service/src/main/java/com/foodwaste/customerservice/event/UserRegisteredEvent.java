package com.foodwaste.customerservice.event;

import lombok.Data;

import java.util.UUID;

@Data
public class UserRegisteredEvent {
    private UUID userId;
    private String name;
    private String role;
}
