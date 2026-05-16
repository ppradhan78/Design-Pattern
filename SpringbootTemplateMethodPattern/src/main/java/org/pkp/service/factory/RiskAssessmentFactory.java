package org.pkp.service.factory;


import org.pkp.service.template.RiskAssessmentTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class RiskAssessmentFactory {

    private final Map<String,
            RiskAssessmentTemplate> strategies;

    public RiskAssessmentFactory(
            Map<String,
                    RiskAssessmentTemplate> strategies) {

        this.strategies = strategies;
    }

    public RiskAssessmentTemplate getStrategy(
            String riskType) {

        return strategies.get(riskType);
    }
}