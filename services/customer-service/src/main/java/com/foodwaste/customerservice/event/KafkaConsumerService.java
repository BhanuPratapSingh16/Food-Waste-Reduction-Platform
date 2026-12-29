package com.foodwaste.customerservice.event;

import com.foodwaste.customerservice.entity.Customer;
import com.foodwaste.customerservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
public class KafkaConsumerService {

    private final ObjectMapper objectMapper;
    private final CustomerRepository customerRepository;

    public KafkaConsumerService(ObjectMapper objectMapper, CustomerRepository customerRepository) {
        this.objectMapper = objectMapper;
        this.customerRepository = customerRepository;
    }

    @KafkaListener(topics = "user-registered", groupId = "customer-service")
    public void consumeUserRegistered(String message){
        try{
            UserRegisteredEvent event = objectMapper.readValue(message, UserRegisteredEvent.class);

            if(!"CUSTOMER".equals(event.getRole())){
                return;
            }

            if(customerRepository.existsById(event.getUserId())){
                log.info("Customer profile already exists");
                return;
            }
            Customer customer = Customer.builder()
                    .id(event.getUserId())
                    .name(event.getName())
                    .build();
            customerRepository.save(customer);

            log.info("Customer profile created {}", event.getUserId());
        } catch (Exception e) {
            throw new RuntimeException("Error in profile creation "+e);
        }
    }
}
