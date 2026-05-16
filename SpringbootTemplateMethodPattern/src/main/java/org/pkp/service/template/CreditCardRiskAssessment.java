package org.pkp.service.template;


import org.pkp.dto.RiskRequest;
import org.pkp.repository.RiskAuditsRepository;
import org.springframework.stereotype.Service;

@Service("CARD")
public class CreditCardRiskAssessment
        extends RiskAssessmentTemplate {

    public CreditCardRiskAssessment(
            RiskAuditsRepository repository) {

        super(repository);
    }

    @Override
    protected Double calculateRiskScore(
            RiskRequest request) {

        double score = 20;

        if(request.getTransactionAmount() > 50000)
            score += 40;

        if(request.getSuspiciousTransactions() > 5)
            score += 50;

        return score;
    }
}