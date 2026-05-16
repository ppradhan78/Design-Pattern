package org.pkp.query.service;

import lombok.RequiredArgsConstructor;
import org.pkp.query.dto.RiskDashboardResponse;
import org.springframework.stereotype.Service;
import org.pkp.query.repository.RiskDashboardRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RiskQueryService {

    private final RiskDashboardRepository repository;

    public List<RiskDashboardResponse> getHighRiskCustomers() {

        return repository.findByRiskStatus("HIGH_RISK")
                .stream()
                .map(risk -> RiskDashboardResponse.builder()
                        .id(risk.getId())
                        .customerName(risk.getCustomerName())
                        .loanAmount(risk.getLoanAmount())
                        .riskScore(risk.getRiskScore())
                        .riskStatus(risk.getRiskStatus())
                        .build())
                .toList();
    }
}