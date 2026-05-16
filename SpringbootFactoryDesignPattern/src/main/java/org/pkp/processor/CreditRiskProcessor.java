package org.pkp.processor;

import org.pkp.dto.RiskRequestDTO;
import org.springframework.stereotype.Component;

@Component("CREDIT")
public class CreditRiskProcessor implements RiskProcessor {

    @Override
    public String evaluateRisk(RiskRequestDTO request) {

        if(request.getTransactionAmount() > 500000) {
            return "HIGH CREDIT RISK";
        }
        return "LOW CREDIT RISK";
    }
}