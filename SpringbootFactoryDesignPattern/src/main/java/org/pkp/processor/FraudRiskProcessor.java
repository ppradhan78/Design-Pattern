package org.pkp.processor;


import org.pkp.dto.RiskRequestDTO;
import org.springframework.stereotype.Component;

@Component("FRAUD")
public class FraudRiskProcessor implements RiskProcessor {

    @Override
    public String evaluateRisk(RiskRequestDTO request) {

        if(request.getTransactionAmount() > 1000000) {
            return "POTENTIAL FRAUD DETECTED";
        }

        return "NO FRAUD DETECTED";
    }
}