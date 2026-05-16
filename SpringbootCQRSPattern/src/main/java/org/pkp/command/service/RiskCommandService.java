package org.pkp.command.service;


import lombok.RequiredArgsConstructor;
import org.pkp.command.dto.CreateRiskCommand;
import org.pkp.command.repository.LoanRiskRepository;
import org.pkp.entity.LoanRiskAssessment;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RiskCommandService {

    private final LoanRiskRepository repository;

    public Long createRiskAssessment(CreateRiskCommand command) {

        int riskScore = calculateRisk(command);

        String status =
                riskScore > 70 ? "HIGH_RISK" : "LOW_RISK";

        LoanRiskAssessment entity =
                LoanRiskAssessment.builder()
                        .customerId(command.getCustomerId())
                        .customerName(command.getCustomerName())
                        .loanAmount(command.getLoanAmount())
                        .riskScore(riskScore)
                        .riskStatus(status)
                        .createdAt(LocalDateTime.now())
                        .build();

        repository.save(entity);

        return entity.getId();
    }

    private int calculateRisk(CreateRiskCommand command) {

        if(command.getLoanAmount().doubleValue() > 1000000) {
            return 85;
        }

        return 45;
    }
}