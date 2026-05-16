package org.pkp.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RiskResponse {

    private String customerId;
    private String riskType;
    private Double riskScore;
    private String decision;
}