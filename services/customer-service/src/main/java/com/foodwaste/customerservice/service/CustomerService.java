package com.foodwaste.customerservice.service;

import com.foodwaste.customerservice.dto.CustomerResponse;
import com.foodwaste.customerservice.dto.UpdateCustomerRequest;
import com.foodwaste.customerservice.entity.Customer;
import com.foodwaste.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerResponse updateMe(UUID id, UpdateCustomerRequest request){
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer does not exist!"));
        customer.setAddress(request.getAddress());
        customer.setCity(request.getCity());
        customer.setState(request.getState());
        customer.setPincode(request.getPincode());
        customerRepository.save(customer);
        return CustomerResponse.builder()
                .id(customer.getId())
                .name(customer.getName())
                .address(customer.getAddress())
                .city(customer.getCity())
                .state(customer.getState())
                .pincode(customer.getPincode())
                .build();
    }
}
