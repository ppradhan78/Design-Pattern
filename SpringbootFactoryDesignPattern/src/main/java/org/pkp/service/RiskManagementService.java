package org.pkp.service;

import org.pkp.dto.RiskRequestDTO;
import org.pkp.entity.RiskAudit;
import org.pkp.factory.RiskProcessorFactory;
import org.pkp.processor.RiskProcessor;
import org.pkp.repository.RiskAuditRepository;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RiskManagementService {

    private final RiskProcessorFactory factory;
    private final RiskAuditRepository repository;

    public String processRisk(RiskRequestDTO request) {

        RiskProcessor processor =
                factory.getProcessor(
                        request.getRiskType().name());

        String result =
                processor.evaluateRisk(request);

        RiskAudit audit = RiskAudit.builder()
                .customerName(request.getCustomerName())
                .transactionAmount(
                        request.getTransactionAmount())
                .riskType(request.getRiskType())
                .riskResult(result)
                .build();

        repository.save(audit);

        return result;
    }
}