package org.pkp.entity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerRiskProfile {

    // Customer Details
    private String customerId;
    private String customerName;
    private String accountNumber;

    // Financial Details
    private Double totalTransactionAmount;

    // Fraud Details
    private Boolean suspiciousActivity;
    private Integer fraudAlerts;

    // Complaint Details
    private Integer complaintCount;

    // Credit Details
    private Integer creditScore;

    // Final Risk
    private String riskLevel;
    private String remarks;
}