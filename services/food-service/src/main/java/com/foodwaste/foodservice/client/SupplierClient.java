package com.foodwaste.foodservice.client;

import com.foodwaste.foodservice.dto.SupplierResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Component
public class SupplierClient {

    private final RestClient supplierRestClient;

    public SupplierClient(RestClient supplierRestClient) {
        this.supplierRestClient = supplierRestClient;
    }

    public SupplierResponse getSupplier(UUID supplierId){
        return supplierRestClient.get()
                .uri("/internal/suppliers/{supplierId}", supplierId)
                .retrieve()
                .body(SupplierResponse.class);
    }
}
