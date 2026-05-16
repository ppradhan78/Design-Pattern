package org.pkp.service;


import org.pkp.entity.CustomerEntity;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    public CustomerEntity getCustomer(String customerId) {

        return CustomerEntity.builder()
                .customerId(customerId)
                .customerName("Prasanta")
                .accountNumber("ACC1001")
                .build();
    }
}