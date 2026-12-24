package com.foodwaste.userservice.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {
    private static final String TOPIC = "user-registered";
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void publishUserRegistered(UserRegisteredEvent event){
        try{
            String message = objectMapper.writeValueAsString(event);
            System.out.println("EVEBT : "+event);
            kafkaTemplate.send(
                TOPIC,
                event.getUserId().toString(),
                message
            ).whenComplete((res, exc) -> {
                if(exc != null){
                    log.error("Failed to publish user registration event: {}", event.getUserId(), exc);
                }
                else{
                    log.info("User registration event published: {}", event.getUserId());
                }
            });
        }
        catch (Exception e){
            throw new RuntimeException("Error in serialization:"+ e);
        }
    }
}
