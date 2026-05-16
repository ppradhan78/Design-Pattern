package org.pkp.service.template;


import org.pkp.dto.RiskRequest;
import org.pkp.repository.RiskAuditsRepository;
import org.springframework.stereotype.Service;

@Service("LOAN")
public class LoanRiskAssessment
        extends RiskAssessmentTemplate {

    public LoanRiskAssessment(
            RiskAuditsRepository repository) {

        super(repository);
    }

    @Override
    protected Double calculateRiskScore(
            RiskRequest request) {

        double score = 100 - request.getCreditScore();

        if(request.getTransactionAmount() > 100000)
            score += 20;

        return score;
    }
}