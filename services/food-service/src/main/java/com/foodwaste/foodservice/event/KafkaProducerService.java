package com.foodwaste.foodservice.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {
    private static final String TOPIC = "food-listed";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void publishFoodListed(FoodListedEvent event){
        try{
            String message = objectMapper.writeValueAsString(event);

            kafkaTemplate.send(
                    TOPIC,
                    event.getId().toString(),
                    message
            ).whenComplete((res, exc) ->{
                if (exc != null){
                    log.error("Failed to publish FoodListedEvent", exc);
                }
                else{
                    log.info("Food listed event successfully published. FOOD ID : {}", event.getId());
                }
            });
        } catch (Exception e) {
            throw new RuntimeException("Error in serialization : "+e);
        }
    }
}
