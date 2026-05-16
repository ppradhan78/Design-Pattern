package org.pkp.processor;

import org.pkp.dto.RiskRequestDTO;
import org.springframework.stereotype.Component;

@Component("AML")
public class AmlRiskProcessor implements RiskProcessor {

    @Override
    public String evaluateRisk(RiskRequestDTO request) {

        if(request.getTransactionAmount() > 2000000) {
            return "AML ALERT GENERATED";
        }

        return "AML CHECK PASSED";
    }
}