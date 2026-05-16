package org.pkp.dto;


import lombok.Data;
import org.pkp.enums.RiskType;

@Data
public class RiskRequestDTO {

    private String customerName;
    private Double transactionAmount;
    private RiskType riskType;
}