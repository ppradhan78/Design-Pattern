package org.pkp.dto.response;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerRiskProfileResponse {

    private String customerId;
    private String customerName;
    private String accountNumber;

    private Double totalTransactionAmount;

    private Boolean suspiciousActivity;
    private Integer fraudAlerts;

    private Integer complaintCount;

    private Integer creditScore;

    private String riskLevel;
    private String remarks;
}