package com.foodwaste.supplierservice.event;

import lombok.Data;

import java.util.UUID;

@Data
public class UserRegisteredEvent {
    private UUID userId;
    private String role;
}
