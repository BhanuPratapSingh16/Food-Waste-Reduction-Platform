package com.foodwaste.supplierservice.event;

import com.foodwaste.supplierservice.entity.Supplier;
import com.foodwaste.supplierservice.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
public class KafkaConsumerService {

    private final ObjectMapper objectMapper;
    private final SupplierRepository supplierRepository;

    public KafkaConsumerService(ObjectMapper objectMapper, SupplierRepository supplierRepository) {
        this.objectMapper = objectMapper;
        this.supplierRepository = supplierRepository;
    }

    @KafkaListener(topics = "user-registered", groupId = "supplier-service")
    public void consumeUserRegistered(String message){
        try {
            UserRegisteredEvent event = objectMapper.readValue(message, UserRegisteredEvent.class);

            if(!"SUPPLIER".equals(event.getRole())){
                return;
            }

            if(supplierRepository.existsById(event.getUserId())){
                log.info("Supplier profile already exists");
                return;
            }

            Supplier supplier = Supplier.builder()
                    .userId(event.getUserId())
                    .build();
            supplierRepository.save(supplier);

            log.info("Supplier profile created : {}", event.getUserId());

        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize user registration event", e);
        }
    }
}
