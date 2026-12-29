package com.foodwaste.userservice.event;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class UserRegisteredEvent {
    private UUID userId;
    private String name;
    private String role;
}
