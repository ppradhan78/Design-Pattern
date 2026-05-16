package org.pkp.service;

import org.pkp.entity.*;
import org.springframework.stereotype.Service;

@Service
public class RiskAggregationService {

    public CustomerRiskProfile buildRiskProfile(
            CustomerEntity customer,
            TransactionEntity transaction,
            FraudEntity fraud,
            ComplaintEntity complaint,
            CreditScoreEntity credit) {

        String riskLevel = calculateRisk(
                fraud,
                complaint,
                credit,
                transaction);

        return CustomerRiskProfile.builder()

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

                // Final Decision
                .riskLevel(riskLevel)
                .remarks("Risk calculated successfully")

                .build();
    }

    private String calculateRisk(
            FraudEntity fraud,
            ComplaintEntity complaint,
            CreditScoreEntity credit,
            TransactionEntity transaction) {

        if (Boolean.TRUE.equals(
                fraud.getSuspiciousActivity())) {

            return "HIGH";
        }

        if (credit.getCreditScore() < 600) {
            return "MEDIUM";
        }

        if (complaint.getComplaintCount() > 5) {
            return "MEDIUM";
        }

        return "LOW";
    }
}