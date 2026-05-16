package org.pkp.service;


import org.pkp.entity.CreditScoreEntity;
import org.springframework.stereotype.Service;

@Service
public class CreditScoreService {

    public CreditScoreEntity getCreditScore(
            String customerId) {

        return CreditScoreEntity.builder()
                .creditScore(580)
                .bureauStatus("RISK")
                .build();
    }
}