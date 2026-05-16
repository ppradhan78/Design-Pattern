package org.pkp.dto;


import lombok.Data;

@Data
public class RiskRequest {

    private String customerId;
    private String riskType;

    private Double transactionAmount;
    private Integer creditScore;
    private Integer suspiciousTransactions;
}