package org.pkp.service.template;


import org.pkp.dto.RiskRequest;
import org.pkp.repository.RiskAuditsRepository;
import org.springframework.stereotype.Service;

@Service("AML")
public class AMLRiskAssessment
        extends RiskAssessmentTemplate {

    public AMLRiskAssessment(
            RiskAuditsRepository repository) {

        super(repository);
    }

    @Override
    protected Double calculateRiskScore(
            RiskRequest request) {

        return request.getSuspiciousTransactions() * 15.0;
    }
}