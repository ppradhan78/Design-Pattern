package org.pkp.service;


import org.pkp.entity.TransactionEntity;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public TransactionEntity getTransactions(
            String customerId) {

        return TransactionEntity.builder()
                .totalTransactionAmount(250000.0)
                .failedTransactions(3)
                .build();
    }
}