package org.pkp.Component;


import org.pkp.dto.response.CustomerRiskProfileResponse;
import org.pkp.entity.*;
import org.springframework.stereotype.Component;

@Component
public class RiskProfileAggregator {

    public CustomerRiskProfileResponse buildRiskProfile(
            CustomerEntity customer,
            TransactionEntity transaction,
            FraudEntity fraud,
            ComplaintEntity complaint,
            CreditScoreEntity credit) {

        String riskLevel = calculateRisk(
                fraud,
                complaint,
                credit);

        return CustomerRiskProfileResponse.builder()

                // Customer
                .customerId(customer.getCustomerId())
                .customerName(customer.getCustomerName())
                .accountNumber(customer.getAccountNumber())

                // Transaction
                .totalTransactionAmount(
                        transaction.getTotalTransactionAmount())

                // Fraud
                .suspiciousActivity(
                        fraud.getSuspiciousActivity())
                .fraudAlerts(
                        fraud.getFraudAlerts())

                // Complaint
                .complaintCount(
                        complaint.getComplaintCount())

                // Credit
                .creditScore(
                        credit.getCreditScore())

                // Final Risk
                .riskLevel(riskLevel)
                .remarks("Risk profile generated")

                .build();
    }

    private String calculateRisk(
            FraudEntity fraud,
            ComplaintEntity complaint,
            CreditScoreEntity credit) {

        if (Boolean.TRUE.equals(
                fraud.getSuspiciousActivity())) {

            return "HIGH";
        }

        if (credit.getCreditScore() < 600) {
            return "MEDIUM";
        }

        if (complaint.getComplaintCount() > 3) {
            return "MEDIUM";
        }

        return "LOW";
    }
}