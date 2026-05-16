package org.pkp.query.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class RiskDashboardResponse {

    private Long id;

    private String customerName;

    private BigDecimal loanAmount;

    private Integer riskScore;

    private String riskStatus;
}