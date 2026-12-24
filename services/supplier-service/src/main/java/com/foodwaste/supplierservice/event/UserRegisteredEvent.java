package com.foodwaste.supplierservice.event;

import lombok.Data;

import java.util.UUID;

@Data
public class UserRegisteredEvent {
    UUID userId;
    String role;
}
