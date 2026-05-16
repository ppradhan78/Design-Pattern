package org.pkp.entity;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransactionEntity {

    private Double totalTransactionAmount;
    private Integer failedTransactions;
}