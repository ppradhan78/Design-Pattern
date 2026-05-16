package org.pkp.service.template;


import org.pkp.dto.RiskRequest;
import org.pkp.dto.RiskResponse;
import org.pkp.entity.RiskAudits;
import org.pkp.repository.RiskAuditsRepository;

public abstract class RiskAssessmentTemplate {

    protected final RiskAuditsRepository repository;

    protected RiskAssessmentTemplate(RiskAuditsRepository repository) {
        this.repository = repository;
    }

    // TEMPLATE METHOD
    public final RiskResponse assessRisk(RiskRequest request) {

        validateRequest(request);

        fetchCustomerData(request);

        Double riskScore = calculateRiskScore(request);

        String decision = generateDecision(riskScore);

        saveAudit(request, riskScore, decision);

        sendNotification(request, decision);

        return new RiskResponse(
                request.getCustomerId(),
                request.getRiskType(),
                riskScore,
                decision
        );
    }

    // Common Steps

    private void validateRequest(RiskRequest request) {
        System.out.println("Validating request...");
    }

    private void fetchCustomerData(RiskRequest request) {
        System.out.println("Fetching customer data...");
    }

    private String generateDecision(Double score) {

        if(score >= 80)
            return "HIGH_RISK";

        if(score >= 50)
            return "MEDIUM_RISK";

        return "LOW_RISK";
    }

    private void saveAudit(RiskRequest request,
                           Double score,
                           String decision) {

        RiskAudits audit = new RiskAudits();

        audit.setCustomerId(request.getCustomerId());
        audit.setRiskType(request.getRiskType());
        audit.setRiskScore(score);
        audit.setDecision(decision);

        repository.save(audit);

        System.out.println("Audit saved...");
    }

    private void sendNotification(RiskRequest request,
                                  String decision) {

        System.out.println("Notification sent...");
    }

    // VARIABLE STEP
    protected abstract Double calculateRiskScore(
            RiskRequest request);
}