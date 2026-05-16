package org.pkp.entity;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerEntity {

    private String customerId;
    private String customerName;
    private String accountNumber;
}