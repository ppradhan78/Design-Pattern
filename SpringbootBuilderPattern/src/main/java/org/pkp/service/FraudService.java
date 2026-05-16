package org.pkp.service;


import org.pkp.entity.FraudEntity;
import org.springframework.stereotype.Service;

@Service
public class FraudService {

    public FraudEntity getFraudData(String customerId) {

        return FraudEntity.builder()
                .suspiciousActivity(true)
                .fraudAlerts(2)
                .build();
    }
}